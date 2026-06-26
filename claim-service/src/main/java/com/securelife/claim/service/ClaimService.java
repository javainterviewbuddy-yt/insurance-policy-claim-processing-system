package com.securelife.claim.service;

import com.securelife.claim.client.PolicyClient;
import com.securelife.claim.dto.ClaimCreateRequest;
import com.securelife.claim.dto.ClaimEvent;
import com.securelife.claim.dto.PolicyResponse;
import com.securelife.claim.entity.Claim;
import com.securelife.claim.entity.ClaimStatusHistory;
import com.securelife.claim.repository.ClaimRepository;
import com.securelife.claim.repository.ClaimStatusHistoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final ClaimStatusHistoryRepository historyRepository;
    private final PolicyClient policyClient;
    private final EventPublisher eventPublisher;

    public ClaimService(ClaimRepository claimRepository,
                        ClaimStatusHistoryRepository historyRepository,
                        PolicyClient policyClient,
                        EventPublisher eventPublisher) {
        this.claimRepository = claimRepository;
        this.historyRepository = historyRepository;
        this.policyClient = policyClient;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public Claim registerClaim(ClaimCreateRequest request) {
        PolicyResponse policy = policyClient.getPolicy(request.getPolicyId());

        if (!"ACTIVE".equalsIgnoreCase(policy.getPolicyStatus())) {
            throw new RuntimeException("Claim cannot be registered because policy is not active");
        }

        if (request.getIncidentDate().isBefore(policy.getStartDate()) || request.getIncidentDate().isAfter(policy.getEndDate())) {
            throw new RuntimeException("Claim date is outside policy coverage period");
        }

        if (request.getClaimAmount().compareTo(policy.getSumInsured()) > 0) {
            throw new RuntimeException("Claim amount cannot be greater than sum insured");
        }

        if (claimRepository.existsByPolicyIdAndClaimTypeAndIncidentDate(request.getPolicyId(), request.getClaimType(), request.getIncidentDate())) {
            throw new RuntimeException("Duplicate claim found for same policy, claim type, and incident date");
        }

        Claim claim = new Claim();
        claim.setClaimNumber("CLM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        claim.setPolicyId(request.getPolicyId());
        claim.setCustomerId(request.getCustomerId());
        claim.setClaimType(request.getClaimType());
        claim.setClaimAmount(request.getClaimAmount());
        claim.setIncidentDate(request.getIncidentDate());
        claim.setClaimReason(request.getClaimReason());
        claim.setClaimStatus("CLAIM_REGISTERED");
        claim.setAssignedTo("CLAIM_AGENT");

        Claim savedClaim = claimRepository.save(claim);
        historyRepository.save(new ClaimStatusHistory(savedClaim.getId(), null, "CLAIM_REGISTERED", "Claim registered successfully", "system"));

        ClaimEvent event = new ClaimEvent(UUID.randomUUID().toString(), "CLAIM_REGISTERED", savedClaim.getClaimNumber(), savedClaim.getId(), savedClaim.getPolicyId(), savedClaim.getCustomerId(), savedClaim.getClaimStatus(), LocalDateTime.now());
        eventPublisher.publish("claim.registered", event);
        eventPublisher.publish("audit.event", event);

        return savedClaim;
    }

    @Transactional
    public Claim approveClaim(Long claimId, BigDecimal approvedAmount, String remarks, String approvedBy) {
        Claim claim = claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        String oldStatus = claim.getClaimStatus();

        if (!"UNDER_REVIEW".equalsIgnoreCase(oldStatus) && !"CLAIM_REGISTERED".equalsIgnoreCase(oldStatus)) {
            throw new RuntimeException("Claim cannot be approved from current status: " + oldStatus);
        }

        claim.setApprovedAmount(approvedAmount);
        claim.setClaimStatus("APPROVED");
        Claim savedClaim = claimRepository.save(claim);
        historyRepository.save(new ClaimStatusHistory(claimId, oldStatus, "APPROVED", remarks, approvedBy));

        ClaimEvent event = new ClaimEvent(UUID.randomUUID().toString(), "CLAIM_APPROVED", savedClaim.getClaimNumber(), savedClaim.getId(), savedClaim.getPolicyId(), savedClaim.getCustomerId(), savedClaim.getClaimStatus(), LocalDateTime.now());
        eventPublisher.publish("claim.approved", event);
        eventPublisher.publish("settlement.initiated", event);
        eventPublisher.publish("audit.event", event);

        return savedClaim;
    }

    @Transactional
    public Claim rejectClaim(Long claimId, String remarks, String rejectedBy) {
        Claim claim = claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        String oldStatus = claim.getClaimStatus();
        claim.setClaimStatus("REJECTED");
        Claim savedClaim = claimRepository.save(claim);
        historyRepository.save(new ClaimStatusHistory(claimId, oldStatus, "REJECTED", remarks, rejectedBy));

        ClaimEvent event = new ClaimEvent(UUID.randomUUID().toString(), "CLAIM_REJECTED", savedClaim.getClaimNumber(), savedClaim.getId(), savedClaim.getPolicyId(), savedClaim.getCustomerId(), savedClaim.getClaimStatus(), LocalDateTime.now());
        eventPublisher.publish("claim.rejected", event);
        eventPublisher.publish("audit.event", event);

        return savedClaim;
    }
}
