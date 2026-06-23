package com.insuranc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insuranc.entity.LifePolicy;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LifePolicyRepository extends JpaRepository<LifePolicy, String> {
	@Query("SELECT l FROM LifePolicy l WHERE l.policyTerm = :term")
	List<LifePolicy> findLifePoliciesByTerm(@Param("term") int term);

}