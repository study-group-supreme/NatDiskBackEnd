package org.example.natdiskbackend.events.service;

import jakarta.persistence.EntityNotFoundException;
import org.example.natdiskbackend.events.dto.EventDto;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {
    private final EventRepository eventRepository;
    private final EventTypeRepository eventTypeRepository;
    private final VenueRepository venueRepository;

    public EventService(EventRepository eventRepository, EventTypeRepository eventTypeRepository, VenueRepository venueRepository) {
        this.eventRepository = eventRepository;
        this.eventTypeRepository = eventTypeRepository;
        this.venueRepository = venueRepository;
    }

    public Event create(EventDto dto) {
        validateDto(dto);
        if (dto.startTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Event can't be made to start in the past");
        }
        Event event = new Event();

        event.setTitle(dto.title().trim());
        event.setDescription(dto.description());
        event.setStartTime(dto.startTime());
        event.setTicketLink(dto.ticketLink());
        event.setSoldOut(dto.isSoldOut());
        if (dto.eventTypeId() != null) {
            event.setEventType(getEventType(dto.eventTypeId()));
        }
        event.setVenue(getVenue(dto.venueId()));

        return eventRepository.save(event);
    }

    //Helper method to get venue
    private Venue getVenue(Integer id) {
        Optional<Venue> foundVenue = venueRepository.findById(id);

        if (foundVenue.isEmpty()) {
            throw new IllegalArgumentException("Unknown venue-id: " + id);
        }

        return foundVenue.get();
    }

    //Helper method to get event-type
    private EventType getEventType(Integer id) {
        Optional<EventType> foundEventType = eventTypeRepository.findById(id);

        if (foundEventType.isEmpty()) {
            throw new IllegalArgumentException("Unknown event-type-id: " + id);
        }

        return foundEventType.get();
    }

    public Event getEventById(Integer id) {
        Optional<Event> foundEvent = eventRepository.findById(id);

        if (foundEvent.isEmpty()) {
            throw new IllegalArgumentException("Unknown event-id: " + id);
        }

        return foundEvent.get();
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Transactional
    public Event update(Integer id, EventDto dto) {
        validateDto(dto);

        String title = dto.title().trim();
        Venue venue = getVenue(dto.venueId());

        Event eventToUpdate = getEventById(id);
        if (dto.eventTypeId() != null) {
            eventToUpdate.setEventType(getEventType(dto.eventTypeId()));
        } else {
            eventToUpdate.setEventType(null);
        }
        eventToUpdate.setTitle(title);
        eventToUpdate.setDescription(dto.description());
        eventToUpdate.setStartTime(dto.startTime());
        eventToUpdate.setTicketLink(dto.ticketLink());
        eventToUpdate.setSoldOut(dto.isSoldOut());

        eventToUpdate.setVenue(venue);

        return eventRepository.save(eventToUpdate);
    }

    private void validateDto(EventDto dto) {
        if (dto.title() == null || dto.title().isBlank()) {
            throw new IllegalArgumentException("Event must have a title");
        }
        if (dto.startTime() == null) {
            throw new IllegalArgumentException("Event must have a date and start time");
        }
        if (dto.venueId() == null) {
            throw new IllegalArgumentException("Event must have a venue");
        }
    }

@Transactional
    public void delete(Integer id) {
        if (!eventRepository.existsById(id)) {
            throw new EntityNotFoundException("The event was not found, and can therefore not be deleted");
        }
        eventRepository.deleteById(id);
    }

    public List<Event> getUpcomingEventsByVenue(Integer venueId) {
        return eventRepository.findByVenueIdAndStartTimeAfterOrderByStartTimeAsc(venueId, LocalDateTime.now());
    }
}
