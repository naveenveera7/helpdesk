package com.project.helpdesk.controller;

import com.project.helpdesk.model.Comment;
import com.project.helpdesk.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/tickets/{ticketId}/comments")
public class CommentController {

    @Autowired
    private CommentRepository repo;

    @PostMapping
    public ResponseEntity<Comment> add(@PathVariable Long ticketId, @RequestBody Comment c){
        // minimal: set ticket reference by id (in real code, fetch ticket entity)
        var ticket = new com.project.helpdesk.model.Ticket();
        ticket.setId(ticketId);
        c.setTicket(ticket);
        return ResponseEntity.ok(repo.save(c));
    }

    @GetMapping
    public ResponseEntity<List<Comment>> list(@PathVariable Long ticketId){
        return ResponseEntity.ok(repo.findByTicketId(ticketId));
    }
}
