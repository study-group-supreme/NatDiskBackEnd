package org.example.natdiskbackend.init_data;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Order(5)
@Component
public class InitDataEvents implements CommandLineRunner {
    private EventRepository eventRepository;
    private EventTypeRepository eventTypeRepository;
    private VenueRepository venueRepository;

    public InitDataEvents(EventRepository eventRepository, EventTypeRepository eventTypeRepository, VenueRepository venueRepository) {
        this.eventRepository = eventRepository;
        this.eventTypeRepository = eventTypeRepository;
        this.venueRepository = venueRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // ---------- GET VENUES (created in InitDataVenue) ----------

        Venue lilleVega = venueRepository.findById(1).get();
        Venue foodSpace = venueRepository.findById(2).get();
        Venue langelinie = venueRepository.findById(3).get();
        // 4 = Bartof Station (inactive, not used)
        Venue banegaarden = venueRepository.findById(5).get();
        Venue turkis = venueRepository.findById(6).get();

        // ---------- GET EVENT TYPES (created in InitDataEventType) ----------

        EventType pornosoul = eventTypeRepository.findById(1).get();
        EventType wonderland = eventTypeRepository.findById(2).get();
        EventType kongFunk = eventTypeRepository.findById(3).get();
        EventType purpleRain = eventTypeRepository.findById(4).get();

        // ---------- EVENTS ----------

        Event nytaar = new Event();
        nytaar.setTitle("Wonderland Nytårsfest");
        nytaar.setDescription("Vi skyder det nye år ind med manér på Langelinie");
        nytaar.setStartTime(LocalDateTime.parse("2026-12-31T21:00"));
        nytaar.setTicketLink("https://natdisk.ticketbutler.io/da/e/natdisk-nytarsaften-2026/");
        nytaar.setSoldOut(false);
        nytaar.setVenue(langelinie);
        nytaar.setEventType(wonderland);
        eventRepository.save(nytaar);

        Event vegaKongFunk = new Event();
        vegaKongFunk.setTitle("Kong Funk på Lille VEGA");
        vegaKongFunk.setDescription("Live-band og deep cuts fra 70'erne og 80'erne");
        vegaKongFunk.setStartTime(LocalDateTime.parse("2027-01-23T22:00"));
        vegaKongFunk.setTicketLink("https://example.com/tickets/vega-kongfunk");
        vegaKongFunk.setSoldOut(false);
        vegaKongFunk.setVenue(lilleVega);
        vegaKongFunk.setEventType(kongFunk);
        eventRepository.save(vegaKongFunk);

        Event foodSpacePornosoul = new Event();
        foodSpacePornosoul.setTitle("Pornosoul i Kødbyen");
        foodSpacePornosoul.setDescription("90'er groove i rustikke rammer");
        foodSpacePornosoul.setStartTime(LocalDateTime.parse("2027-02-13T22:00"));
        foodSpacePornosoul.setTicketLink("https://example.com/tickets/foodspace-pornosoul");
        foodSpacePornosoul.setSoldOut(true);
        foodSpacePornosoul.setVenue(foodSpace);
        foodSpacePornosoul.setEventType(pornosoul);
        eventRepository.save(foodSpacePornosoul);

        Event aarhusPurpleRain = new Event();
        aarhusPurpleRain.setTitle("Purple Rain Aarhus");
        aarhusPurpleRain.setDescription("Prince-hyldesten krydser landet og lander på Turkis");
        aarhusPurpleRain.setStartTime(LocalDateTime.parse("2027-03-20T22:00"));
        aarhusPurpleRain.setTicketLink("https://example.com/tickets/aarhus-purplerain");
        aarhusPurpleRain.setSoldOut(false);
        aarhusPurpleRain.setVenue(turkis);
        aarhusPurpleRain.setEventType(purpleRain);
        eventRepository.save(aarhusPurpleRain);

        Event sommerfest = new Event();
        sommerfest.setTitle("Wonderland Sommerfest");
        sommerfest.setDescription("Lyskæder, sommerluft og et brag af en aften på Banegaarden");
        sommerfest.setStartTime(LocalDateTime.parse("2027-07-03T20:00"));
        sommerfest.setTicketLink("https://example.com/tickets/sommerfest");
        sommerfest.setSoldOut(false);
        sommerfest.setVenue(banegaarden);
        sommerfest.setEventType(wonderland);
        eventRepository.save(sommerfest);

        Event sommerfestLange = new Event();
        sommerfestLange.setTitle("Pornosoul Langelinie");
        sommerfestLange.setDescription("Langelinie smelter og glider i havet");
        sommerfestLange.setStartTime(LocalDateTime.parse("2027-07-05T20:00"));
        sommerfestLange.setTicketLink("https://example.com/tickets/sommerfest");
        sommerfestLange.setSoldOut(false);
        sommerfestLange.setVenue(langelinie);
        sommerfestLange.setEventType(pornosoul);
        eventRepository.save(sommerfestLange);
    }
}