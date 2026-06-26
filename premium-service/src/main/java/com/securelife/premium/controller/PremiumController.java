package com.securelife.premium.controller;

import com.securelife.premium.dto.PremiumRequest;
import com.securelife.premium.dto.PremiumResponse;
import com.securelife.premium.service.PremiumCalculationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/premium")
public class PremiumController {

    private final PremiumCalculationService premiumCalculationService;

    public PremiumController(PremiumCalculationService premiumCalculationService) {
        this.premiumCalculationService = premiumCalculationService;
    }

    @PostMapping("/calculate")
    public PremiumResponse calculate(@Valid @RequestBody PremiumRequest request) {
        return premiumCalculationService.calculatePremium(request);
    }
}
