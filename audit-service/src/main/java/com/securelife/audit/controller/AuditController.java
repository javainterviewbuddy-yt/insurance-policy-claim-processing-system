package com.securelife.audit.controller;

import com.securelife.audit.entity.AuditLog;
import com.securelife.audit.repository.AuditLogRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/audit")
public class AuditController {

    private final AuditLogRepository auditLogRepository;

    public AuditController(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @GetMapping
    public List<AuditLog> getAllAuditLogs() {
        return auditLogRepository.findAll();
    }

    @GetMapping("/reference/{referenceId}")
    public List<AuditLog> getAuditByReference(@PathVariable String referenceId) {
        return auditLogRepository.findByReferenceId(referenceId);
    }
}
