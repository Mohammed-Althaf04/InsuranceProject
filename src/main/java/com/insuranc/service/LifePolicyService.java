package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.LifePolicy;
import com.insuranc.exception.ResourceNotFoundException;
import com.insuranc.repository.LifePolicyRepository;

@Service
public class LifePolicyService {

    @Autowired
    private LifePolicyRepository lifePolicyRepository;

    public LifePolicy saveLifePolicy(LifePolicy lifePolicy) {
        lifePolicy.setType("LIFE");
        return lifePolicyRepository.save(lifePolicy);
    }

    public List<LifePolicy> getAllLifePolicies() {
        return lifePolicyRepository.findAll();
    }

    public LifePolicy getLifePolicyById(String policyNum) {
        return lifePolicyRepository.findById(policyNum)
                .orElseThrow(() -> new ResourceNotFoundException("Life Policy not found with ID: " + policyNum));
    }
    public List<LifePolicy> getLifePoliciesByTerm(int term) {
        return lifePolicyRepository.findLifePoliciesByTerm(term);
    }
}