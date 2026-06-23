package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.LifePolicy;
import com.insuranc.service.LifePolicyService;

@RestController
@RequestMapping("/life-policies")
public class LifePolicyController {

    @Autowired
    private LifePolicyService lifePolicyService;

    @PostMapping
    public LifePolicy addLifePolicy(@jakarta.validation.Valid @RequestBody LifePolicy lifePolicy) {
        return lifePolicyService.saveLifePolicy(lifePolicy);
    }

    @GetMapping
    public List<LifePolicy> getAllLifePolicies() {
        return lifePolicyService.getAllLifePolicies();
    }

    @GetMapping("/{policyNum}")
    public LifePolicy getLifePolicyById(@PathVariable String policyNum) {
        return lifePolicyService.getLifePolicyById(policyNum);
    }
    @GetMapping("/term/{term}")
    public List<LifePolicy> getLifePoliciesByTerm(@PathVariable int term) {
        return lifePolicyService.getLifePoliciesByTerm(term);
    }
    
}