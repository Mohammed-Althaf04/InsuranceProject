package com.insuranc.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "claim")
public class Claim {

	@Id
	@NotBlank(message = "Claim ID is required")
	private String claimId;

	@NotBlank(message = "Claim status is required")
	private String status;

    @ManyToOne
    @JoinColumn(name = "policy_num")
    private Policy policy;

    @ManyToOne
    @JoinColumn(name = "agent_id")
    private Agent agent;

    public Claim() {
    }

    public String getClaimId() {
        return claimId;
    }

    public void setClaimId(String claimId) {
        this.claimId = claimId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Policy getPolicy() {
        return policy;
    }

    public void setPolicy(Policy policy) {
        this.policy = policy;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }
}