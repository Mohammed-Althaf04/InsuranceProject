package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.HousePolicy;
import com.insuranc.service.HousePolicyService;

@RestController
@RequestMapping("/house-policies")
public class HousePolicyController {

    @Autowired
    private HousePolicyService housePolicyService;

    @PostMapping
    public HousePolicy addHousePolicy(@jakarta.validation.Valid @RequestBody HousePolicy policy) {
        return housePolicyService.saveHousePolicy(policy);
    }

    @GetMapping
    public List<HousePolicy> getAllHousePolicies() {
        return housePolicyService.getAllHousePolicies();
    }

    @GetMapping("/{policyNum}")
    public HousePolicy getHousePolicyById(@PathVariable String policyNum) {
        return housePolicyService.getHousePolicyById(policyNum);
    }
}