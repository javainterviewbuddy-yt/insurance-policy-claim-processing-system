package com.securelife.document.repository;

import com.securelife.document.model.ClaimDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ClaimDocumentRepository extends MongoRepository<ClaimDocument, String> {
    List<ClaimDocument> findByClaimId(Long claimId);
}
