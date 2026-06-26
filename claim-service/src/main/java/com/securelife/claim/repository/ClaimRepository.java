package com.securelife.claim.repository;

import com.securelife.claim.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
    Optional<Claim> findByClaimNumber(String claimNumber);
    List<Claim> findByPolicyId(Long policyId);
    boolean existsByPolicyIdAndClaimTypeAndIncidentDate(Long policyId, String claimType, LocalDate incidentDate);
}
