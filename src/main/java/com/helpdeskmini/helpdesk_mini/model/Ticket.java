package com.helpdeskmini.helpdesk_mini.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String status = "OPEN";
    private LocalDateTime createdAt = LocalDateTime.now();
}
