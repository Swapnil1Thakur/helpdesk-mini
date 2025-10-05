package com.helpdeskmini.helpdesk_mini.controller;

import com.helpdeskmini.helpdesk_mini.model.Ticket;
import com.helpdeskmini.helpdesk_mini.model.Comment;
import com.helpdeskmini.helpdesk_mini.repository.TicketRepository;
import com.helpdeskmini.helpdesk_mini.repository.CommentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class TicketController {

    private final TicketRepository ticketRepo;
    private final CommentRepository commentRepo;

    public TicketController(TicketRepository t, CommentRepository c) {
        this.ticketRepo = t;
        this.commentRepo = c;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "ok");
    }

    @PostMapping("/tickets")
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return ticketRepo.save(ticket);
    }

    @GetMapping("/tickets")
    public List<Ticket> listTickets() {
        return ticketRepo.findAll();
    }

    @GetMapping("/tickets/{id}")
    public Optional<Ticket> getTicket(@PathVariable Long id) {
        return ticketRepo.findById(id);
    }

    @PostMapping("/tickets/{id}/comments")
    public Comment addComment(@PathVariable Long id, @RequestBody Comment comment) {
        comment.setTicketId(id);
        return commentRepo.save(comment);
    }

    @GetMapping("/tickets/{id}/comments")
    public List<Comment> getComments(@PathVariable Long id) {
        return commentRepo.findByTicketId(id);
    }
}
