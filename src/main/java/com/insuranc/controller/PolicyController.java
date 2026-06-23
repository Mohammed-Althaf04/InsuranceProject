package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.Policy;
import com.insuranc.service.PolicyService;

@RestController
@RequestMapping("/policies")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    @PostMapping
    public Policy addPolicy(@jakarta.validation.Valid @RequestBody Policy policy) {
        return policyService.savePolicy(policy);
 
    }

    @GetMapping
    public List<Policy> getAllPolicies() {
        return policyService.getAllPolicies();
    }
    @GetMapping("/{policyNum}")
    public Policy getPolicyById(@PathVariable String policyNum) {
        return policyService.getPolicyById(policyNum);
    }
}