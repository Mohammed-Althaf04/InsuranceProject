package com.insuranc.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "policy")
@Inheritance(strategy = InheritanceType.JOINED)
public class Policy {

    @Id
    @NotBlank(message = "Policy Number is required")
    private String policyNum;

    @NotBlank(message = "Policy Type is required")
    private String type;

    @Positive(message = "Term Price must be greater than 0")
    private double termPrice;

    @JsonBackReference
    @ManyToOne
    @JoinColumn(name = "cust_id")
    private Customer customer;

    public Policy() {
    }

    public String getPolicyNum() {
        return policyNum;
    }

    public void setPolicyNum(String policyNum) {
        this.policyNum = policyNum;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getTermPrice() {
        return termPrice;
    }

    public void setTermPrice(double termPrice) {
        this.termPrice = termPrice;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }
}