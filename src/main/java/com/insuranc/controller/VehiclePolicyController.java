package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.VehiclePolicy;
import com.insuranc.service.VehiclePolicyService;

@RestController
@RequestMapping("/vehicle-policies")
public class VehiclePolicyController {

    @Autowired
    private VehiclePolicyService vehiclePolicyService;

    @PostMapping
    public VehiclePolicy addVehiclePolicy(@jakarta.validation.Valid @RequestBody VehiclePolicy policy) {
        return vehiclePolicyService.saveVehiclePolicy(policy);
    }

    @GetMapping
    public List<VehiclePolicy> getAllVehiclePolicies() {
        return vehiclePolicyService.getAllVehiclePolicies();
    }

    @GetMapping("/{policyNum}")
    public VehiclePolicy getVehiclePolicyById(@PathVariable String policyNum) {
        return vehiclePolicyService.getVehiclePolicyById(policyNum);
    }
    @GetMapping("/type/{vehicleType}")
    public List<VehiclePolicy> getVehiclePoliciesByType(@PathVariable String vehicleType) {
        return vehiclePolicyService.getVehiclePoliciesByType(vehicleType);
    }
}