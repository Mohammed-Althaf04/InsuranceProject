package com.insuranc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.insuranc.entity.HousePolicy;

public interface HousePolicyRepository extends JpaRepository<HousePolicy, String> {

}