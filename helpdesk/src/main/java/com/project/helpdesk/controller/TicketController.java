package com.project.helpdesk.controller;

import com.project.helpdesk.model.Ticket;
import com.project.helpdesk.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;


    @PostMapping("/rise")
    public ResponseEntity<Ticket> create(@RequestBody Ticket ticket){

        return ResponseEntity.ok(ticketService.create(ticket));
    }

    @GetMapping("/limit")
    public ResponseEntity<Page<Ticket>> list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ticketService.list(PageRequest.of(page, size)));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Ticket>> listAll() {
        return ResponseEntity.ok(ticketService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id){
        return ResponseEntity.ok(ticketService.get(id));
    }
    @PutMapping("/status/{id}")
    public ResponseEntity<Ticket> updateStatus(@PathVariable Long id,@RequestBody Ticket t){
        return new ResponseEntity<>(ticketService.updateStatus(id,t), HttpStatus.OK);
    }
}

