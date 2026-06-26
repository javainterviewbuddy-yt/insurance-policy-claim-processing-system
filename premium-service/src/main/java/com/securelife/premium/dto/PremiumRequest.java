package com.securelife.premium.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class PremiumRequest {
    @NotNull
    private Long customerId;
    @NotBlank
    private String policyType;
    @NotNull
    @Positive
    private BigDecimal sumInsured;
    @Min(1)
    private int customerAge;
    private boolean addOnCover;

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
