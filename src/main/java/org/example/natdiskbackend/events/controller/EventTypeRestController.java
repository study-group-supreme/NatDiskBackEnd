package org.example.natdiskbackend.events.controller;

import org.example.natdiskbackend.events.dto.EventTypeDto;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.service.EventTypeService;
import org.springframework.http.HttpStatus;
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

    @PostMapping()
    public ResponseEntity<EventType> postEventType(@RequestBody EventTypeDto dto) {
        EventType created = eventTypeService.create(dto);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/get")
    public ResponseEntity<List<EventType>> getAllEventTypes() {
        List<EventType> allEventTypes = eventTypeService.getAllActiveEventTypes();
        return new ResponseEntity<>(allEventTypes, HttpStatus.OK);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<EventType> getEventTypeById(@PathVariable int id) {
        EventType eventType = eventTypeService.getEventTypeById(id);
        return new ResponseEntity<>(eventType, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventType> updateEventTypeById(@PathVariable int id, @RequestBody EventTypeDto eventTypeDto) {
        return ResponseEntity.ok(eventTypeService.update(id, eventTypeDto));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<EventType> deactivateEventType(@PathVariable int id) {
        return ResponseEntity.ok(eventTypeService.deactivate(id));
    }


}
