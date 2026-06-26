package com.securelife.policy.client;

import com.securelife.policy.dto.PremiumRequest;
import com.securelife.policy.dto.PremiumResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "premium-service", url = "${services.premium-service.url}")
public interface PremiumClient {
    @PostMapping("/premium/calculate")
    PremiumResponse calculatePremium(@RequestBody PremiumRequest request);
}
