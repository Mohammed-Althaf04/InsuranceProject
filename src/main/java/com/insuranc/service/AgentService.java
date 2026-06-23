package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.Agent;
import com.insuranc.repository.AgentRepository;
import com.insuranc.exception.ResourceNotFoundException;

@Service
public class AgentService {

    @Autowired
    private AgentRepository agentRepository;

    public Agent saveAgent(Agent agent) {
        return agentRepository.save(agent);
    }

    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }
    public Agent getAgentById(String agentId) {
        return agentRepository.findById(agentId)
                .orElseThrow(() ->
                    new ResourceNotFoundException("Agent not found with ID: " + agentId));
    }
}