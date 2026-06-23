package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.Policy;
import com.insuranc.repository.PolicyRepository;
import com.insuranc.exception.ResourceNotFoundException;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    public Policy savePolicy(Policy policy) {
        return policyRepository.save(policy);
    }

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }
    public Policy getPolicyById(String policyNum) {
        return policyRepository.findById(policyNum)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Policy not found with ID: " + policyNum));
    }
}