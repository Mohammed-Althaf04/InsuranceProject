package com.insuranc.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.HealthPolicy;
import com.insuranc.repository.HealthPolicyRepository;

@Service
public class HealthPolicyService {

    @Autowired
    private HealthPolicyRepository healthPolicyRepository;

    public HealthPolicy saveHealthPolicy(HealthPolicy policy) {
        policy.setType("HEALTH");
        return healthPolicyRepository.save(policy);
    }
    public List<HealthPolicy> getHealthPoliciesByNetworkType(String networkType) {
        return healthPolicyRepository.findByNetworkType(networkType);
    }

    public List<HealthPolicy> getAllHealthPolicies() {
        return healthPolicyRepository.findAll();
    }
}