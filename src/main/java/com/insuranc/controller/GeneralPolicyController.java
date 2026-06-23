package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.GeneralPolicy;
import com.insuranc.service.GeneralPolicyService;

@RestController
@RequestMapping("/general-policies")
public class GeneralPolicyController {

    @Autowired
    private GeneralPolicyService generalPolicyService;

    @PostMapping
    public GeneralPolicy addGeneralPolicy(@jakarta.validation.Valid @RequestBody GeneralPolicy policy) {
        return generalPolicyService.saveGeneralPolicy(policy);
    }

    @GetMapping
    public List<GeneralPolicy> getAllGeneralPolicies() {
        return generalPolicyService.getAllGeneralPolicies();
    }

    @GetMapping("/{policyNum}")
    public GeneralPolicy getGeneralPolicyById(@PathVariable String policyNum) {
        return generalPolicyService.getGeneralPolicyById(policyNum);
    }
}