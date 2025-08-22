package com.project.helpdesk.repository;

import com.project.helpdesk.model.Agent;
import com.project.helpdesk.model.AgentSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AgentRepository extends JpaRepository<Agent, Long> {
    List<Agent> findBySkillAndAvailableTrue(AgentSkill skill);
}
