package com.securelife.claim.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "claim_status_history")
public class ClaimStatusHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long claimId;
    private String oldStatus;
    private String newStatus;
    private String remarks;
    private String updatedBy;
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() { updatedAt = LocalDateTime.now(); }

    public ClaimStatusHistory() {}

    public ClaimStatusHistory(Long claimId, String oldStatus, String newStatus, String remarks, String updatedBy) {
        this.claimId = claimId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.remarks = remarks;
        this.updatedBy = updatedBy;
    }

    public Long getId() { return id; }
    public Long getClaimId() { return claimId; }
    public String getOldStatus() { return oldStatus; }
    public String getNewStatus() { return newStatus; }
    public String getRemarks() { return remarks; }
    public String getUpdatedBy() { return updatedBy; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
