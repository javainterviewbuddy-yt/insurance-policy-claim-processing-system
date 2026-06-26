package com.securelife.premium.service;

import com.hazelcast.core.HazelcastInstance;
import com.hazelcast.map.IMap;
import com.securelife.premium.dto.PremiumRequest;
import com.securelife.premium.dto.PremiumResponse;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PremiumCalculationService {

    private final HazelcastInstance hazelcastInstance;

    public PremiumCalculationService(HazelcastInstance hazelcastInstance) {
        this.hazelcastInstance = hazelcastInstance;
    }

    public PremiumResponse calculatePremium(PremiumRequest request) {
        IMap<String, BigDecimal> ruleCache = hazelcastInstance.getMap("premium-rules-cache");
        BigDecimal rate = ruleCache.computeIfAbsent(request.getPolicyType(), this::defaultRateForPolicyType);

        BigDecimal basePremium = request.getSumInsured().multiply(rate).setScale(2, RoundingMode.HALF_UP);

        if (request.getCustomerAge() > 50) {
            basePremium = basePremium.add(basePremium.multiply(BigDecimal.valueOf(0.15)));
        }

        if (request.isAddOnCover()) {
            basePremium = basePremium.add(BigDecimal.valueOf(1200));
        }

        BigDecimal tax = basePremium.multiply(BigDecimal.valueOf(0.18)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal discount = basePremium.compareTo(BigDecimal.valueOf(15000)) > 0 ? BigDecimal.valueOf(500) : BigDecimal.ZERO;
        BigDecimal finalPremium = basePremium.add(tax).subtract(discount).setScale(2, RoundingMode.HALF_UP);

        return new PremiumResponse(basePremium, tax, discount, finalPremium, "HAZELCAST_RULE_" + request.getPolicyType());
    }

    private BigDecimal defaultRateForPolicyType(String policyType) {
        if ("LIFE".equalsIgnoreCase(policyType)) {
            return BigDecimal.valueOf(0.012);
        }
        if ("HEALTH".equalsIgnoreCase(policyType)) {
            return BigDecimal.valueOf(0.018);
        }
        return BigDecimal.valueOf(0.015);
    }
}
