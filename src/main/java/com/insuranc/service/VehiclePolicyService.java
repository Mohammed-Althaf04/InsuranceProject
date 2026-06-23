package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.VehiclePolicy;
import com.insuranc.exception.ResourceNotFoundException;
import com.insuranc.repository.VehiclePolicyRepository;

@Service
public class VehiclePolicyService {

    @Autowired
    private VehiclePolicyRepository vehiclePolicyRepository;

    public VehiclePolicy saveVehiclePolicy(VehiclePolicy policy) {
        policy.setType("GENERAL");
        return vehiclePolicyRepository.save(policy);
    }

    public List<VehiclePolicy> getAllVehiclePolicies() {
        return vehiclePolicyRepository.findAll();
    }

    public VehiclePolicy getVehiclePolicyById(String policyNum) {
        return vehiclePolicyRepository.findById(policyNum)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Vehicle Policy not found with ID: " + policyNum));
    }
    public List<VehiclePolicy> getVehiclePoliciesByType(String vehicleType) {
        return vehiclePolicyRepository.findByVehicleType(vehicleType);
    }
}