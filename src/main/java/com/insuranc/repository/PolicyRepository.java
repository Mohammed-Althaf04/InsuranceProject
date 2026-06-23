package com.insuranc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.insuranc.entity.Policy;

public interface PolicyRepository extends JpaRepository<Policy, String> {
}