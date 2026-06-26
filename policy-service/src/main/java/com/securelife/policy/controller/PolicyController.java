package com.securelife.policy.controller;

import com.securelife.policy.dto.PolicyCreateRequest;
import com.securelife.policy.entity.InsurancePolicy;
import com.securelife.policy.repository.PolicyRepository;
import com.securelife.policy.service.PolicyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/policies")
public class PolicyController {

    private final PolicyService policyService;
    private final PolicyRepository policyRepository;

    public PolicyController(PolicyService policyService, PolicyRepository policyRepository) {
        this.policyService = policyService;
        this.policyRepository = policyRepository;
    }

    @PostMapping
    public InsurancePolicy createPolicy(@Valid @RequestBody PolicyCreateRequest request) {
        return policyService.createPolicy(request);
    }

    @GetMapping("/{policyId}")
    public InsurancePolicy getPolicy(@PathVariable Long policyId) {
        return policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
    }

    @GetMapping("/customer/{customerId}")
    public List<InsurancePolicy> getPoliciesByCustomer(@PathVariable Long customerId) {
        return policyRepository.findByCustomerId(customerId);
    }

    @PutMapping("/{policyId}/status")
    public InsurancePolicy updatePolicyStatus(@PathVariable Long policyId, @RequestParam String status) {
        InsurancePolicy policy = policyRepository.findById(policyId)
                .orElseThrow(() -> new RuntimeException("Policy not found"));
        policy.setPolicyStatus(status);
        return policyRepository.save(policy);
    }
}
