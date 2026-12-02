package org.example.natdiskbackend.events;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Order(3)
@Component
public class InnitDataEvents implements CommandLineRunner {
    private EventTypeRepository eventTypeRepository;

    public InnitDataEvents(EventTypeRepository eventTypeRepository, VenueRepository venueRepository) {
        this.eventTypeRepository = eventTypeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        EventType eventType = new EventType();
        eventType.setTitle("Wonderland");
        eventType.setDescription("Alle de store hits!");
        eventType.setPlaylistUrl("https://open.spotify.com/playlist/5u2Kw2hq38bYijujRRLmOv");
        eventTypeRepository.save(eventType);

    }
}

