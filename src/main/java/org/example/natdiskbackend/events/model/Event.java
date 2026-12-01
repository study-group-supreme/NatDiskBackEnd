package org.example.natdiskbackend.events.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String title;
    private String description;
    private LocalDateTime startTime;
    private String TicketLink;
    private Boolean isSoldOut;
    @ManyToOne
    @JoinColumn(name = "event_type_id")
   private EventType eventType;
    @ManyToOne
    @JoinColumn(name = "venue_id")

}
