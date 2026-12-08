package org.example.natdiskbackend.events.controller;

import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.service.EventTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/eventtype")
public class EventTypeRestController {
    private EventTypeService eventTypeService;

    public EventTypeRestController(EventTypeService eventTypeService) {
        this.eventTypeService = eventTypeService;
    }

    @PostMapping("/post")
    public ResponseEntity<EventType> postEventType(@RequestBody EventType eventType) {
        EventType eventTypeToBeCreated = eventTypeService.createEventType(eventType);
        return new ResponseEntity<>(eventTypeToBeCreated, HttpStatus.CREATED);
    }

    @GetMapping("/get")
    public ResponseEntity<List<EventType>> getAllEventTypes() {
        List<EventType> allEventTypes = eventTypeService.getAllEventTypes();
        return new ResponseEntity<>(allEventTypes, HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<EventType> getEventTypeById(@PathVariable int id) {
        EventType eventType = eventTypeService.getEventTypeById(id);
        return new ResponseEntity<>(eventType, HttpStatus.OK);
    }
}
