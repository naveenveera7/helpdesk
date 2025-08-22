package com.project.helpdesk.controller;

import com.project.helpdesk.model.Agent;
import com.project.helpdesk.model.Ticket;
import com.project.helpdesk.model.TicketStatus;
import com.project.helpdesk.repository.AgentRepository;
import com.project.helpdesk.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/agents")
public class AgentsController {

    @Autowired
    private AgentRepository repo;
    @Autowired
    private TicketService service;

    @PostMapping("/add")
    public ResponseEntity<Agent> add(@RequestBody Agent a){
        return ResponseEntity.ok(repo.save(a));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Agent>> allAgents(){

        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/tickets/{id}")
    public ResponseEntity<List<Ticket>> getTickets(@PathVariable Long id){
        Agent a=repo.findById(id).orElse(null);

        if (a!=null) {
            List<Ticket> r=new ArrayList<>();
            for (Long tl:a.getTickets()) {
                r.add(service.get(tl));
            }
            return ResponseEntity.ok(r);
        }else {
            return ResponseEntity.ofNullable(null);
        }
    }
    @GetMapping("/closed/{agentId}")
    public ResponseEntity<List<Ticket>> getClosedTickets(@PathVariable Long agentId){
        Agent a=repo.findById(agentId).orElse(null);

        if(a!=null) {
            List<Long> l=a.getTickets();
            List<Ticket> r = new ArrayList<>();
            for (Long t1 : l) {
                if ( service.get(t1).getStatus()== TicketStatus.CLOSED) {
                    r.add(service.get(t1));
                }
            }

            return new ResponseEntity<>(r, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/active/{id}")
    public ResponseEntity<List<Ticket>> getActiveTickets(@PathVariable Long id){
        Agent a=repo.findById(id).orElse(null);

        if(a!=null) {
            List<Long> l=a.getTickets();
            List<Ticket> r = new ArrayList<>();
            for (Long t1 : l) {
                if ( service.get(t1).getStatus()== TicketStatus.OPEN) {
                    r.add(service.get(t1));
                }
            }

            return new ResponseEntity<>(r, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
