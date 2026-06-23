package com.insuranc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.insuranc.entity.Payment;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PaymentRepository extends JpaRepository<Payment, String> {
	
	@Query("SELECT p FROM Payment p WHERE p.policy.policyNum = :policyNum")
	List<Payment> findPaymentsByPolicyNum(@Param("policyNum") String policyNum);
}