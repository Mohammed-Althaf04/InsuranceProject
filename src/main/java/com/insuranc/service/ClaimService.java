package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.Claim;
import com.insuranc.repository.ClaimRepository;

@Service
public class ClaimService {

    @Autowired
    private ClaimRepository claimRepository;

    public Claim saveClaim(Claim claim) {
        claim.setStatus("SUBMITTED");
        return claimRepository.save(claim);
    }

    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    public Claim getClaimById(String claimId) {
        return claimRepository.findById(claimId)
                .orElseThrow(() -> new com.insuranc.exception.ResourceNotFoundException("Claim not found with ID: " + claimId));
    
    }
    public List<Claim> getClaimsByStatus(String status) {
        return claimRepository.findClaimsByStatus(status);
    }

    public Claim approveClaim(String claimId) {
        Claim claim = claimRepository.findById(claimId).orElse(null);

        if (claim != null) {
            claim.setStatus("APPROVED");
            return claimRepository.save(claim);
        }

        return null;
    }

    public Claim rejectClaim(String claimId) {
        Claim claim = claimRepository.findById(claimId).orElse(null);

        if (claim != null) {
            claim.setStatus("REJECTED");
            return claimRepository.save(claim);
        }

        return null;
    }
}