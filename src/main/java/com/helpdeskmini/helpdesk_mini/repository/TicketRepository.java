package com.helpdeskmini.helpdesk_mini.repository;

import com.helpdeskmini.helpdesk_mini.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {}