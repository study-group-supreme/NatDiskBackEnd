package org.example.natdiskbackend.events.service;

import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EventTypeService {
    private EventTypeRepository eventTypeRepository;

    public EventTypeService(EventTypeRepository eventTypeRepository) {
        this.eventTypeRepository = eventTypeRepository;
    }

    public EventType createEventType(EventType eventType) {
        if (eventType.getTitle() == null || eventType.getTitle().isEmpty())
            throw new IllegalArgumentException("Et tema skal have en title");
        if (eventType.getDescription() == null || eventType.getDescription().isEmpty())
            throw new IllegalArgumentException("Et tema skal have en beskrivelse");
        if (eventTypeRepository.existsByTitleIgnoreCase(eventType.getTitle())) {
            throw new IllegalArgumentException("Et tema med den titel findes allerede");
        }
        return eventTypeRepository.save(eventType);
    }

    public List<EventType> getAllEventTypes() {
        return eventTypeRepository.findAll();
    }

    public EventType getEventTypeById(int id) {
        Optional<EventType> foundEventType = eventTypeRepository.findById(id);

        if (foundEventType.isEmpty()) {
            throw new IllegalArgumentException("Ukendt tema id: " + id);
        }
        return foundEventType.get();
    }
}
