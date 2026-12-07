package org.example.natdiskbackend.events.service;

import jakarta.persistence.EntityNotFoundException;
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
        if (event.getTitle() == null || event.getTitle().isBlank()) {
            throw new IllegalArgumentException("Event must have a title");
        }
        if (event.getStartTime() == null) {
            throw new IllegalArgumentException("An event must have a start time");
        }
        if (event.getStartTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("You cannot create an event that already took place");
        }
        if (event.getVenue() == null) {
            throw new IllegalArgumentException("An event must have a venue assigned");
        }
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(int id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Event does not exist"));
    }

    public Event updateEvent(int id, Event event) {

        if (event.getTitle() == null || event.getTitle().isBlank()) {
            throw new IllegalArgumentException("Event must have a title");
        }
        if (event.getStartTime() == null) {
            throw new IllegalArgumentException("An event must have a start time");
        }
        if (event.getVenue() == null) {
            throw new IllegalArgumentException("An event must have a venue assigned");
        }

        Event existing = eventRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Event does not exist"));

        existing.setTitle(event.getTitle());
        existing.setDescription(event.getDescription());
        existing.setStartTime(event.getStartTime());
        existing.setTicketLink(event.getTicketLink());
        existing.setSoldOut(event.getSoldOut());
        existing.setEventType(event.getEventType());
        existing.setVenue(event.getVenue());

        return eventRepository.save(existing);
    }
}
