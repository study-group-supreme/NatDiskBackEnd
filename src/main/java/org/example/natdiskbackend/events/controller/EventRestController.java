package org.example.natdiskbackend.events.controller;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class EventRestController {
    private EventService eventService;

    public EventRestController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping("/postEvent")
    public ResponseEntity<Event> postEvent(@RequestBody Event event) {
        Event eventToBeCreated = eventService.createEvent(event);
        return new ResponseEntity<>(eventToBeCreated, HttpStatus.CREATED);
    }
}
