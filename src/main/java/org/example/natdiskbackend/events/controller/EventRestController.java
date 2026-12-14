package org.example.natdiskbackend.events.controller;

import org.example.natdiskbackend.events.dto.EventDto;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/event")
public class EventRestController {
    private EventService eventService;

    public EventRestController(EventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping()
    public ResponseEntity<Event> postEvent(@RequestBody EventDto eventDto) {
        Event eventToBeCreated = eventService.create(eventDto);
        return new ResponseEntity<>(eventToBeCreated, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> allEvents = eventService.getAllEvents();
        return new ResponseEntity<>(allEvents, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable int id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> updateEventById(@PathVariable int id, @RequestBody EventDto eventDto) {
        return ResponseEntity.ok(eventService.update(id, eventDto));
    }

    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable int id) {
        eventService.delete(id);
    }

    @GetMapping("/venue/{venueId}")
    public ResponseEntity<List<Event>> getUpcomingEventsByVenue(@PathVariable Integer venueId) {
        return ResponseEntity.ok(eventService.getUpcomingEventsByVenue(venueId));
    }

}
