package com.project.helpdesk.service;

import com.project.helpdesk.model.Agent;
import com.project.helpdesk.model.AgentSkill;
import com.project.helpdesk.model.Ticket;
import com.project.helpdesk.model.User;
import com.project.helpdesk.repository.AgentRepository;
import com.project.helpdesk.repository.TicketRepository;
import com.project.helpdesk.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TicketService {

    @Autowired
    private TicketRepository repo;
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private AgentRepository agentrepo;

    public Ticket create(Ticket ticket){
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
        String name=auth.getName();
        User u=userRepo.findByEmail(name).orElse(null);
        List<Agent> candidates=agentrepo.findBySkillAndAvailableTrue(AgentSkill.valueOf(ticket.getIssueType().name()));
        ticket.setCreatedBy(u.getId());
        ticket.setAssignedTo(candidates.getFirst().getId());
        Ticket t1=repo.save(ticket);
        Agent al=agentrepo.findById(candidates.getFirst().getId()).orElse(null);
                if(al!=null && al.getTickets()==null){
                    al.setTickets(new ArrayList<>());
                    al.getTickets().add(t1.getId());
                }else if(al!=null){
                    al.getTickets().add(t1.getId());
                }

        System.out.println(candidates);
        System.out.println(t1);
        agentrepo.save(al);
        return t1;
    }
    public Ticket get(Long id){ return repo.findById(id).orElse(null); }
    public Page<Ticket> list(Pageable p){ return repo.findAll(p); }
    public Page<Ticket> listByStatus(com.project.helpdesk.model.TicketStatus status, Pageable p){ return repo.findByStatus(status, p); }

    public List<Ticket> listAll() {
        return repo.findAll();
    }

    public Ticket updateStatus(Long id,Ticket t) {
        Ticket ticket=get(id);
        ticket.setStatus(t.getStatus());
        return repo.save(ticket);
    }
}