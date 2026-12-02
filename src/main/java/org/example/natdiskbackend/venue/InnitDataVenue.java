package org.example.natdiskbackend.venue;

import org.example.natdiskbackend.address.model.Address;
import org.example.natdiskbackend.address.model.City;
import org.example.natdiskbackend.address.repository.AddressRepository;
import org.example.natdiskbackend.address.repository.CityRepository;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.example.natdiskbackend.venue.service.VenueService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Order(4)
@Component
public class InnitDataVenue implements CommandLineRunner {
   private VenueRepository venueRepository;
   private AddressRepository addressRepository;
   private CityRepository cityRepository;
   private EventRepository eventRepository;
   private EventTypeRepository eventTypeRepository;

    public InnitDataVenue(VenueRepository venueRepository, AddressRepository addressRepository, CityRepository cityRepository, EventRepository eventRepository, EventTypeRepository eventTypeRepository) {
        this.venueRepository = venueRepository;
        this.addressRepository = addressRepository;
        this.cityRepository = cityRepository;
        this.eventRepository = eventRepository;
        this.eventTypeRepository = eventTypeRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        City city = new City();
        city.setName("Græsted");
        city.setZip("3230");

        cityRepository.save(city);

        Address address = new Address();
        address.setCity(city);
        address.setStreetName("Breddam");
        address.setStreetNumber("3B");
        addressRepository.save(address);


        Venue venue = new Venue();
        venue.setActive(true);
        venue.setAddress(address);
        venue.setCapacity(12);
        venue.setName("testVenue");
        venue.setVenueUrl("www.testVenue.com");
        venueRepository.save(venue);

        EventType eventType = new EventType();
        eventType.setTitle("Wonderland");
        eventType.setDescription("Alle de store hits!");
        eventType.setPlaylistUrl("https://open.spotify.com/playlist/5u2Kw2hq38bYijujRRLmOv");
        eventTypeRepository.save(eventType);

        Event event = new Event();
        event.setVenue(venue);
        event.setTitle("test");
        event.setTicketLink("www.test.com");
        event.setStartTime(LocalDateTime.parse("2027-12-12T12:12"));
        event.setSoldOut(false);
        event.setEventType(eventType);
        event.setDescription("test");

        eventRepository.save(event);
    }
}
