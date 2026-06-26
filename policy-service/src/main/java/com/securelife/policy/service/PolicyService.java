package com.securelife.policy.service;

import com.securelife.policy.client.PremiumClient;
import com.securelife.policy.dto.PolicyCreateRequest;
import com.securelife.policy.dto.PremiumRequest;
import com.securelife.policy.dto.PremiumResponse;
import com.securelife.policy.entity.InsurancePolicy;
import com.securelife.policy.repository.PolicyRepository;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
public class PolicyService {

    private final PolicyRepository policyRepository;
    private final PremiumClient premiumClient;

    public PolicyService(PolicyRepository policyRepository, PremiumClient premiumClient) {
        this.policyRepository = policyRepository;
        this.premiumClient = premiumClient;
    }

    public InsurancePolicy createPolicy(PolicyCreateRequest request) {
        PremiumResponse premiumResponse = premiumClient.calculatePremium(
                new PremiumRequest(request.getCustomerId(), request.getPolicyType(), request.getSumInsured(), request.getCustomerAge(), request.isAddOnCover())
        );

        InsurancePolicy policy = new InsurancePolicy();
        policy.setPolicyNumber("POL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        policy.setCustomerId(request.getCustomerId());
        policy.setPolicyType(request.getPolicyType());
        policy.setSumInsured(request.getSumInsured());
        policy.setPremiumAmount(premiumResponse.getFinalPremium());
        policy.setStartDate(request.getStartDate());
        policy.setEndDate(request.getEndDate());
        policy.setPolicyStatus("ACTIVE");

        return policyRepository.save(policy);
    }
}
