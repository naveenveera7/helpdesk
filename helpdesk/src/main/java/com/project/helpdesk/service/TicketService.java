package com.project.helpdesk.service;

import com.project.helpdesk.model.Ticket;
import com.project.helpdesk.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    private TicketRepository repo;

    public Ticket create(Ticket ticket){ return repo.save(ticket); }
    public Optional<Ticket> get(Long id){ return repo.findById(id); }
    public Page<Ticket> list(Pageable p){ return repo.findAll(p); }
    public Page<Ticket> listByStatus(com.project.helpdesk.model.TicketStatus status, Pageable p){ return repo.findByStatus(status, p); }
}