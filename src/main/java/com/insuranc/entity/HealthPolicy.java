package com.insuranc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "health_policy")
public class HealthPolicy extends Policy {

    @NotBlank(message = "Network type is required")
    private String networkType;

    @Positive(message = "Co-pay must be greater than 0")
    private double coPay;

    public HealthPolicy() {
    }

    public String getNetworkType() {
        return networkType;
    }

    public void setNetworkType(String networkType) {
        this.networkType = networkType;
    }

    public double getCoPay() {
        return coPay;
    }

    public void setCoPay(double coPay) {
        this.coPay = coPay;
    }
}