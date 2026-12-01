package org.example.natdiskbackend.events.service;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {
    private EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event createEvent(Event event) {
        if (event.getTitle() == null || event.getTitle().isEmpty())
            throw new IllegalArgumentException("Event must have a title");
        if (event.getStartTime().isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("You cannot create an event that already took place");
        if (event.getVenue() == null)
            throw new IllegalArgumentException("An event must have a venue assigned");
        return eventRepository.save(event);
    }
    public List<Event> getAllEvents(){
        return eventRepository.findAll();
    }
}
