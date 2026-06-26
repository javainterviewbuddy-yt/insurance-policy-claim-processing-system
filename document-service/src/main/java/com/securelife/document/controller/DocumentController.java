package com.securelife.document.controller;

import com.securelife.document.model.ClaimDocument;
import com.securelife.document.repository.ClaimDocumentRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    private final ClaimDocumentRepository repository;
    private final RabbitTemplate rabbitTemplate;

    @Value("${insurance.rabbitmq.exchange}")
    private String exchangeName;

    public DocumentController(ClaimDocumentRepository repository, RabbitTemplate rabbitTemplate) {
        this.repository = repository;
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping("/metadata")
    public ClaimDocument saveDocumentMetadata(@RequestBody ClaimDocument document) {
        document.setUploadedAt(LocalDateTime.now());
        document.setVerificationStatus("PENDING");
        ClaimDocument saved = repository.save(document);
        rabbitTemplate.convertAndSend(exchangeName, "document.uploaded", Map.of(
                "eventType", "DOCUMENT_UPLOADED",
                "claimId", saved.getClaimId(),
                "documentId", saved.getDocumentId(),
                "documentType", saved.getDocumentType()
        ));
        return saved;
    }

    @GetMapping("/claim/{claimId}")
    public List<ClaimDocument> getDocumentsByClaim(@PathVariable Long claimId) {
        return repository.findByClaimId(claimId);
    }

    @PutMapping("/{documentId}/verify")
    public ClaimDocument verifyDocument(@PathVariable String documentId,
                                        @RequestParam String status,
                                        @RequestParam String remarks) {
        ClaimDocument document = repository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Document not found"));
        document.setVerificationStatus(status);
        document.setVerificationRemarks(remarks);
        return repository.save(document);
    }
}
