package com.insuranc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.insuranc.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, String> {

    @Query("SELECT c FROM Claim c WHERE c.status = :status")
    List<Claim> findClaimsByStatus(@Param("status") String status);
}