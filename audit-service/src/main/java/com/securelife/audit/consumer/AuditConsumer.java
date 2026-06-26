package com.securelife.audit.consumer;

import com.securelife.audit.entity.AuditLog;
import com.securelife.audit.repository.AuditLogRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import java.util.Map;

@Component
public class AuditConsumer {

    private final AuditLogRepository auditLogRepository;

    public AuditConsumer(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    @RabbitListener(queues = "audit.event.queue")
    public void handleAuditEvent(Map<String, Object> event) {
        AuditLog auditLog = new AuditLog();
        auditLog.setEventId(String.valueOf(event.get("eventId")));
        auditLog.setModuleName("CLAIM_SERVICE");
        auditLog.setReferenceId(String.valueOf(event.get("claimNumber")));
        auditLog.setAction(String.valueOf(event.get("eventType")));
        auditLog.setPerformedBy("system");
        auditLog.setDetails(event.toString());
        auditLogRepository.save(auditLog);
        System.out.println("Audit event stored: " + event);
    }
}
