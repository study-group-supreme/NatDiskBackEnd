package org.example.natdiskbackend.init_data;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Order(3)
@Component
public class InitDataEventType implements CommandLineRunner {
    private EventTypeRepository eventTypeRepository;

    public InitDataEventType(EventTypeRepository eventTypeRepository, VenueRepository venueRepository) {
        this.eventTypeRepository = eventTypeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        EventType pornosoul = new EventType();
        pornosoul.setTitle("Pornosoul");
        pornosoul.setDescription("En hyldest til 90’ernes unikke groove - forvent R&B, Jamiroquai og D’Angelo i lange, sveddrivende baner. Absolut ingen eurodance at finde her, venner!");
        pornosoul.setPlaylistUrl("https://open.spotify.com/playlist/3pPxpKF54WIS3HtqJ8KnMT");
        eventTypeRepository.save(pornosoul);

        EventType wonderland = new EventType();
        wonderland.setTitle("Wonderland");
        wonderland.setDescription("Creme de la creme, det absolutte tårnhøje skylag af kun de mest krops-sønderrivende tophits og slam-dunks. Forvent som minimum én hviledag til benene og spring leg day over i dagene op til, for det bliver simpelthen ikke vildere!");
        wonderland.setPlaylistUrl("https://open.spotify.com/playlist/1u6NT6nH79zuDRyRJgxIf1");
        eventTypeRepository.save(wonderland);

        EventType kongFunk = new EventType();
        kongFunk.setTitle("Kong Funk");
        kongFunk.setDescription("Nic’s hemmelige darling er og vil altid være den tonstunge funk der smelter på tungen - en aften der udelukkende består af møgbeskidte deep cuts fra 70’erne og 80’erne. Nasty, simpelthen!");
        kongFunk.setPlaylistUrl("https://open.spotify.com/playlist/6VNfeD5DShYSyVRLARXmtH");
        eventTypeRepository.save(kongFunk);

        EventType purpleRain = new EventType();
        purpleRain.setTitle("Purple Rain");
        purpleRain.setDescription("En hyldest til The Artist Formerly Known As Prince - en ustoppelig kavalkade af Nic’s møjsommeligt udvalgte prime cuts fra funk-fyrstens massive bagkatalog. Både til superfans og de nysgerrige, samt alle indimellem!");
        purpleRain.setPlaylistUrl("https://open.spotify.com/playlist/5XCIVZJtOKSUK7Tlalv7n3");
        eventTypeRepository.save(purpleRain);
    }
}

