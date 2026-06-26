package com.securelife.claim.repository;

import com.securelife.claim.entity.ClaimStatusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClaimStatusHistoryRepository extends JpaRepository<ClaimStatusHistory, Long> {
    List<ClaimStatusHistory> findByClaimId(Long claimId);
}
