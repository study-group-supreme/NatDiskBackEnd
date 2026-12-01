package org.example.natdiskbackend.events.controller;

import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.service.EventTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class EventTypeRestController {
    private EventTypeService eventTypeService;

    public EventTypeRestController(EventTypeService eventTypeService) {
        this.eventTypeService = eventTypeService;
    }

    @PostMapping("/postEventType")
    public ResponseEntity<EventType> postEventType(@RequestBody EventType eventType) {
        EventType eventTypeToBeCreated = eventTypeService.createEventType(eventType);
        return new ResponseEntity<>(eventTypeToBeCreated, HttpStatus.CREATED);
    }

    @GetMapping("/getEventType")
    public ResponseEntity<List<EventType>> getAllEventTypes() {
        List<EventType> allEventTypes = eventTypeService.getAllEventTypes();
        return new ResponseEntity<>(allEventTypes, HttpStatus.OK);
    }
}
