package org.example.natdiskbackend.events.controller;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/getEvent")
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> allEvents = eventService.getAllEvents();
        return new ResponseEntity<>(allEvents, HttpStatus.OK);
    }
}
