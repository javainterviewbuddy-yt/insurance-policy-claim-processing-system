package com.securelife.notification.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/notifications/health")
    public String health() {
        return "Notification Service is running";
    }
}
