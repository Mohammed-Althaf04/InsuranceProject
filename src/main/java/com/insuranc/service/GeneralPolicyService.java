package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.GeneralPolicy;
import com.insuranc.exception.ResourceNotFoundException;
import com.insuranc.repository.GeneralPolicyRepository;

@Service
public class GeneralPolicyService {

    @Autowired
    private GeneralPolicyRepository generalPolicyRepository;

    public GeneralPolicy saveGeneralPolicy(GeneralPolicy policy) {
        policy.setType("GENERAL");
        return generalPolicyRepository.save(policy);
    }

    public List<GeneralPolicy> getAllGeneralPolicies() {
        return generalPolicyRepository.findAll();
    }

    public GeneralPolicy getGeneralPolicyById(String policyNum) {
        return generalPolicyRepository.findById(policyNum)
                .orElseThrow(() ->
                        new ResourceNotFoundException("General Policy not found with ID: " + policyNum));
    }
}