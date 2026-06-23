package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.HousePolicy;
import com.insuranc.exception.ResourceNotFoundException;
import com.insuranc.repository.HousePolicyRepository;

@Service
public class HousePolicyService {

    @Autowired
    private HousePolicyRepository housePolicyRepository;

    public HousePolicy saveHousePolicy(HousePolicy policy) {
        policy.setType("GENERAL");
        return housePolicyRepository.save(policy);
    }

    public List<HousePolicy> getAllHousePolicies() {
        return housePolicyRepository.findAll();
    }

    public HousePolicy getHousePolicyById(String policyNum) {
        return housePolicyRepository.findById(policyNum)
                .orElseThrow(() ->
                        new ResourceNotFoundException("House Policy not found with ID: " + policyNum));
    }
}