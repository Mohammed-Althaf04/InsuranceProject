package com.insuranc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.List;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "customer")
public class Customer {

	@Id
	@NotBlank(message = "Customer ID is required")
	private String custId;

	@NotBlank(message = "Customer name is required")
	@Size(min = 3, max = 30, message = "Name must be between 3 and 30 characters")
	private String firstName;

	@NotBlank(message = "SSN is required")
	@Size(min = 9, max = 12, message = "Invalid SSN")
	private String ssn;
    
    @JsonManagedReference
    
    @OneToMany(mappedBy = "customer")
    private List<Policy> policies;

    public Customer() {
    }

    public String getCustId() {
        return custId;
    }

    public void setCustId(String custId) {
        this.custId = custId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getSsn() {
        return ssn;
    }

    public void setSsn(String ssn) {
        this.ssn = ssn;
    }
    public List<Policy> getPolicies() {
        return policies;
    }

    public void setPolicies(List<Policy> policies) {
        this.policies = policies;
    }
}