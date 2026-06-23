package com.insuranc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.insuranc.entity.HealthPolicy;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface HealthPolicyRepository extends JpaRepository<HealthPolicy, String> {
	@Query("SELECT h FROM HealthPolicy h WHERE h.networkType = :networkType")
	List<HealthPolicy> findByNetworkType(@Param("networkType") String networkType);
}