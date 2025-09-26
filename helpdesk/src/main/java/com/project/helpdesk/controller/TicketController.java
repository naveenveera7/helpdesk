package com.project.helpdesk.controller;

import com.project.helpdesk.model.Ticket;
import com.project.helpdesk.model.User;
import com.project.helpdesk.service.TicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.util.ReflectionUtils;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tickets")
@RequiredArgsConstructor
public class TicketController {

    private final TicketService ticketService;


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
    public ResponseEntity<Ticket> get(@PathVariable Long id){
        return ResponseEntity.ok(ticketService.get(id));
    }

    @PutMapping("/status/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','AGENT')")
    public ResponseEntity<Ticket> updateStatus(@PathVariable Long id,@RequestBody Ticket t){
        return new ResponseEntity<>(ticketService.updateStatus(id,t), HttpStatus.OK);
    }
}

