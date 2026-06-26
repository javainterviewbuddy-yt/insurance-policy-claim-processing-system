package com.securelife.claim.client;

import com.securelife.claim.dto.PolicyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "policy-service", url = "${services.policy-service.url}")
public interface PolicyClient {
    @GetMapping("/policies/{policyId}")
    PolicyResponse getPolicy(@PathVariable("policyId") Long policyId);
}
