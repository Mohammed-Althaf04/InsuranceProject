package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.Agent;
import com.insuranc.service.AgentService;

@RestController
@RequestMapping("/agents")
public class AgentController {

    @Autowired
    private AgentService agentService;

    @PostMapping
    public Agent addAgent(@jakarta.validation.Valid @RequestBody Agent agent) {
        return agentService.saveAgent(agent);
    }

    @GetMapping
    public List<Agent> getAllAgents() {
        return agentService.getAllAgents();
    }
    @GetMapping("/{agentId}")
    public Agent getAgentById(@PathVariable String agentId) {
        return agentService.getAgentById(agentId);
    }
}