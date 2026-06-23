package com.insuranc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.insuranc.entity.GeneralPolicy;

public interface GeneralPolicyRepository extends JpaRepository<GeneralPolicy, String> {

}