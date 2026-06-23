package com.insuranc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "life_policy")
public class LifePolicy extends Policy {

    @NotBlank(message = "Nominee name is required")
    private String nomineeName;

    @Positive(message = "Sum assured must be greater than 0")
    private double sumAssured;

    @Positive(message = "Policy term must be greater than 0")
    private int policyTerm;

    public LifePolicy() {
    }

    public String getNomineeName() {
        return nomineeName;
    }

    public void setNomineeName(String nomineeName) {
        this.nomineeName = nomineeName;
    }

    public double getSumAssured() {
        return sumAssured;
    }

    public void setSumAssured(double sumAssured) {
        this.sumAssured = sumAssured;
    }

    public int getPolicyTerm() {
        return policyTerm;
    }

    public void setPolicyTerm(int policyTerm) {
        this.policyTerm = policyTerm;
    }
}