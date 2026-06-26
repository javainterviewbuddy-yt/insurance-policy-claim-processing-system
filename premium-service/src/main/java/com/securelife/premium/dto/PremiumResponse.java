package com.securelife.premium.dto;

import java.math.BigDecimal;

public class PremiumResponse {
    private BigDecimal basePremium;
    private BigDecimal taxAmount;
    private BigDecimal discountAmount;
    private BigDecimal finalPremium;
    private String ruleApplied;

    public PremiumResponse(BigDecimal basePremium, BigDecimal taxAmount, BigDecimal discountAmount, BigDecimal finalPremium, String ruleApplied) {
        this.basePremium = basePremium;
        this.taxAmount = taxAmount;
        this.discountAmount = discountAmount;
        this.finalPremium = finalPremium;
        this.ruleApplied = ruleApplied;
    }

    public BigDecimal getBasePremium() { return basePremium; }
    public BigDecimal getTaxAmount() { return taxAmount; }
    public BigDecimal getDiscountAmount() { return discountAmount; }
    public BigDecimal getFinalPremium() { return finalPremium; }
    public String getRuleApplied() { return ruleApplied; }
}
