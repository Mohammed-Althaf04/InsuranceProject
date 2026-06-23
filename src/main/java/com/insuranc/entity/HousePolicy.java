package com.insuranc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "house_policy")
public class HousePolicy extends GeneralPolicy {

    @NotBlank(message = "House Address is required")
    private String houseAddress;

    @NotBlank(message = "House Type is required")
    private String houseType;

    @Positive(message = "Construction Year must be valid")
    private int constructionYear;

    public HousePolicy() {
    }

    public String getHouseAddress() {
        return houseAddress;
    }

    public void setHouseAddress(String houseAddress) {
        this.houseAddress = houseAddress;
    }

    public String getHouseType() {
        return houseType;
    }

    public void setHouseType(String houseType) {
        this.houseType = houseType;
    }

    public int getConstructionYear() {
        return constructionYear;
    }

    public void setConstructionYear(int constructionYear) {
        this.constructionYear = constructionYear;
    }
}