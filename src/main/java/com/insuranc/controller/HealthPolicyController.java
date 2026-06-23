package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.HealthPolicy;
import com.insuranc.service.HealthPolicyService;

@RestController
@RequestMapping("/health-policies")
public class HealthPolicyController {

    @Autowired
    private HealthPolicyService healthPolicyService;

    @PostMapping
    public HealthPolicy addHealthPolicy(@RequestBody HealthPolicy policy) {
        return healthPolicyService.saveHealthPolicy(policy);
    }

    @GetMapping
    public List<HealthPolicy> getAllHealthPolicies() {
        return healthPolicyService.getAllHealthPolicies();
    }
    @GetMapping("/network/{networkType}")
    public List<HealthPolicy> getHealthPoliciesByNetworkType(@PathVariable String networkType) {
        return healthPolicyService.getHealthPoliciesByNetworkType(networkType);
    }
}