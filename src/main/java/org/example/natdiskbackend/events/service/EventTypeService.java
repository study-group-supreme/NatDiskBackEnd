package org.example.natdiskbackend.events.service;

import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.dto.EventTypeDto;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EventTypeService {
    private EventTypeRepository eventTypeRepository;

    public EventTypeService(EventTypeRepository eventTypeRepository) {
        this.eventTypeRepository = eventTypeRepository;
    }

    public EventType create(EventTypeDto dto) {
        if (dto.title() == null || dto.title().isBlank())
            throw new IllegalArgumentException("Et tema skal have en title");
        if (dto.description() == null || dto.description().isBlank())
            throw new IllegalArgumentException("Et tema skal have en beskrivelse");
        if (eventTypeRepository.existsByTitleIgnoreCase(dto.title()))
            throw new IllegalArgumentException("Et tema med den titel findes allerede");

        EventType eventType = new EventType();
        eventType.setTitle(dto.title());
        eventType.setDescription(dto.description());
        eventType.setPlaylistUrl(dto.playlistUrl());
        return eventTypeRepository.save(eventType);
    }

    public List<EventType> getAllActiveEventTypes() {
        return eventTypeRepository.findByActiveTrue();
    }

    public EventType getEventTypeById(int id) {
        Optional<EventType> foundEventType = eventTypeRepository.findById(id);

        if (foundEventType.isEmpty()) {
            throw new IllegalArgumentException("Ukendt tema id: " + id);
        }
        return foundEventType.get();
    }

    @Transactional
    public EventType update(Integer id, EventTypeDto dto) {
        validateDto(dto);

        String title = dto.title().trim();
        String description = dto.description().trim();

        if (eventTypeRepository.existsByTitleIgnoreCaseAndIdNot(title, id)) {
            throw new IllegalArgumentException("Et tema med den titel findes allerede");
        }

        EventType eventTypeToUpdate = getEventTypeById(id);

        eventTypeToUpdate.setTitle(title);
        eventTypeToUpdate.setDescription(description);
        eventTypeToUpdate.setPlaylistUrl(dto.playlistUrl());

        return eventTypeRepository.save(eventTypeToUpdate);

    }

    private void validateDto(EventTypeDto dto) {
        if (dto.title() == null || dto.title().isBlank()) {
            throw new IllegalArgumentException(("Event type must have a title"));
        }
        if (dto.description() == null || dto.description().isBlank()) {
            throw new IllegalArgumentException("Event type must have a description");
        }
    }

    public EventType deactivate(int id) {
        EventType eventTypeToDeactivate = getEventTypeById(id);

        eventTypeToDeactivate.setActive(false);

        return eventTypeRepository.save(eventTypeToDeactivate);
    }
}
