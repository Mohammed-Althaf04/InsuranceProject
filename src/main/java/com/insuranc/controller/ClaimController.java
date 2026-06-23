package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.Claim;
import com.insuranc.service.ClaimService;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimService claimService;

    @PostMapping
    public Claim submitClaim(@jakarta.validation.Valid @RequestBody Claim claim) {
        return claimService.saveClaim(claim);
    }

    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }

    @GetMapping("/{claimId}")
    public Claim getClaimById(@PathVariable String claimId) {
        return claimService.getClaimById(claimId);
    }

    @PutMapping("/{claimId}/approve")
    public Claim approveClaim(@PathVariable String claimId) {
        return claimService.approveClaim(claimId);
    }

    @PutMapping("/{claimId}/reject")
    public Claim rejectClaim(@PathVariable String claimId) {
        return claimService.rejectClaim(claimId);
    }

    @GetMapping("/{claimId}/status")
    public String getClaimStatus(@PathVariable String claimId) {
        return claimService.getClaimById(claimId).getStatus();
    }
    @GetMapping("/status/{status}")
    public List<Claim> getClaimsByStatus(@PathVariable String status) {
        return claimService.getClaimsByStatus(status);
    }
}