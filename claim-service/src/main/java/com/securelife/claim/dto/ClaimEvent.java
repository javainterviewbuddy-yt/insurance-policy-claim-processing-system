package com.securelife.claim.dto;

import java.time.LocalDateTime;

public class ClaimEvent {
    private String eventId;
    private String eventType;
    private String claimNumber;
    private Long claimId;
    private Long policyId;
    private Long customerId;
    private String status;
    private LocalDateTime eventTime;

    public ClaimEvent() {}

    public ClaimEvent(String eventId, String eventType, String claimNumber, Long claimId, Long policyId, Long customerId, String status, LocalDateTime eventTime) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.claimNumber = claimNumber;
        this.claimId = claimId;
        this.policyId = policyId;
        this.customerId = customerId;
        this.status = status;
        this.eventTime = eventTime;
    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public String getClaimNumber() { return claimNumber; }
    public void setClaimNumber(String claimNumber) { this.claimNumber = claimNumber; }
    public Long getClaimId() { return claimId; }
    public void setClaimId(Long claimId) { this.claimId = claimId; }
    public Long getPolicyId() { return policyId; }
    public void setPolicyId(Long policyId) { this.policyId = policyId; }
    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getEventTime() { return eventTime; }
    public void setEventTime(LocalDateTime eventTime) { this.eventTime = eventTime; }
}
