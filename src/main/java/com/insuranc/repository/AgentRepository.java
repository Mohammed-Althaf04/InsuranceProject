package com.insuranc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.insuranc.entity.Agent;

public interface AgentRepository extends JpaRepository<Agent, String> {
}