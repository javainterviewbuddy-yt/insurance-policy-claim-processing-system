package com.securelife.claim.controller;

import com.securelife.claim.dto.ClaimCreateRequest;
import com.securelife.claim.entity.Claim;
import com.securelife.claim.entity.ClaimStatusHistory;
import com.securelife.claim.repository.ClaimRepository;
import com.securelife.claim.repository.ClaimStatusHistoryRepository;
import com.securelife.claim.service.ClaimService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    private final ClaimService claimService;
    private final ClaimRepository claimRepository;
    private final ClaimStatusHistoryRepository historyRepository;

    public ClaimController(ClaimService claimService, ClaimRepository claimRepository, ClaimStatusHistoryRepository historyRepository) {
        this.claimService = claimService;
        this.claimRepository = claimRepository;
        this.historyRepository = historyRepository;
    }

    @PostMapping
    public Claim registerClaim(@Valid @RequestBody ClaimCreateRequest request) {
        return claimService.registerClaim(request);
    }

    @GetMapping("/{claimId}")
    public Claim getClaim(@PathVariable Long claimId) {
        return claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
    }

    @GetMapping("/policy/{policyId}")
    public List<Claim> getClaimsByPolicy(@PathVariable Long policyId) {
        return claimRepository.findByPolicyId(policyId);
    }

    @GetMapping("/{claimId}/history")
    public List<ClaimStatusHistory> getClaimHistory(@PathVariable Long claimId) {
        return historyRepository.findByClaimId(claimId);
    }

    @PutMapping("/{claimId}/approve")
    public Claim approveClaim(@PathVariable Long claimId,
                              @RequestParam BigDecimal approvedAmount,
                              @RequestParam(defaultValue = "Approved") String remarks,
                              @RequestParam(defaultValue = "claim-manager") String approvedBy) {
        return claimService.approveClaim(claimId, approvedAmount, remarks, approvedBy);
    }

    @PutMapping("/{claimId}/reject")
    public Claim rejectClaim(@PathVariable Long claimId,
                             @RequestParam(defaultValue = "Rejected") String remarks,
                             @RequestParam(defaultValue = "claim-manager") String rejectedBy) {
        return claimService.rejectClaim(claimId, remarks, rejectedBy);
    }
}
