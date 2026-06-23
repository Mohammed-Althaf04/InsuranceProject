package com.insuranc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "general_policy")
@Inheritance(strategy = InheritanceType.JOINED)
public class GeneralPolicy extends Policy {

    @NotBlank(message = "Coverage type is required")
    private String coverageType;

    @Positive(message = "Coverage amount must be greater than 0")
    private double coverageAmount;

    public GeneralPolicy() {
    }

    public String getCoverageType() {
        return coverageType;
    }

    public void setCoverageType(String coverageType) {
        this.coverageType = coverageType;
    }

    public double getCoverageAmount() {
        return coverageAmount;
    }

    public void setCoverageAmount(double coverageAmount) {
        this.coverageAmount = coverageAmount;
    }
}