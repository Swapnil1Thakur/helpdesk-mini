package com.helpdeskmini.helpdesk_mini.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ticketId;
    private String text;
    private LocalDateTime createdAt = LocalDateTime.now();
}