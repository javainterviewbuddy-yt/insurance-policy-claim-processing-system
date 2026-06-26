package com.securelife.policy.dto;

import java.math.BigDecimal;

public class PremiumRequest {
    private Long customerId;
    private String policyType;
    private BigDecimal sumInsured;
    private int customerAge;
    private boolean addOnCover;

    public PremiumRequest() {}

    public PremiumRequest(Long customerId, String policyType, BigDecimal sumInsured, int customerAge, boolean addOnCover) {
        this.customerId = customerId;
        this.policyType = policyType;
        this.sumInsured = sumInsured;
        this.customerAge = customerAge;
        this.addOnCover = addOnCover;
    }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public String getPolicyType() { return policyType; }
    public void setPolicyType(String policyType) { this.policyType = policyType; }
    public BigDecimal getSumInsured() { return sumInsured; }
    public void setSumInsured(BigDecimal sumInsured) { this.sumInsured = sumInsured; }
    public int getCustomerAge() { return customerAge; }
    public void setCustomerAge(int customerAge) { this.customerAge = customerAge; }
    public boolean isAddOnCover() { return addOnCover; }
    public void setAddOnCover(boolean addOnCover) { this.addOnCover = addOnCover; }
}
