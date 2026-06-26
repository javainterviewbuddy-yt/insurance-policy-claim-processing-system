package com.securelife.audit.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String eventId;
    private String moduleName;
    private String referenceId;
    private String action;
    private String performedBy;
    @Column(columnDefinition = "TEXT")
    private String details;
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() { createdAt = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setEventId(String eventId) { this.eventId = eventId; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }
    public void setReferenceId(String referenceId) { this.referenceId = referenceId; }
    public void setAction(String action) { this.action = action; }
    public void setPerformedBy(String performedBy) { this.performedBy = performedBy; }
    public void setDetails(String details) { this.details = details; }
    public String getEventId() { return eventId; }
    public String getModuleName() { return moduleName; }
    public String getReferenceId() { return referenceId; }
    public String getAction() { return action; }
    public String getPerformedBy() { return performedBy; }
    public String getDetails() { return details; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
