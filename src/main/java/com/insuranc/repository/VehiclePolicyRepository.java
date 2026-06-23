package com.insuranc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.insuranc.entity.VehiclePolicy;

public interface VehiclePolicyRepository extends JpaRepository<VehiclePolicy, String> {

    @Query("SELECT v FROM VehiclePolicy v WHERE v.vehicleType = :vehicleType")
    List<VehiclePolicy> findByVehicleType(@Param("vehicleType") String vehicleType);

}