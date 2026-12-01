package org.example.natdiskbackend.events.controller;

import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.service.EventTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
