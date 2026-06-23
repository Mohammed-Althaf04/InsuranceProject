package com.insuranc.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "agent")
public class Agent {

	@Id
	@NotBlank(message = "Agent ID is required")
	private String agentId;

	@NotBlank(message = "Agent name is required")
	@Size(min = 3, max = 30, message = "Agent name must be between 3 and 30 characters")
	private String name;

    public Agent() {
    }

    public String getAgentId() {
        return agentId;
    }

    public void setAgentId(String agentId) {
        this.agentId = agentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}