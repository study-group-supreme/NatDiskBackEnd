package org.example.natdiskbackend.init_data;

import org.example.natdiskbackend.content_url.model.ContentUrl;
import org.example.natdiskbackend.content_url.repository.ContentUrlRepository;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.pages.model.Page;
import org.example.natdiskbackend.pages.repository.PageRepository;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(6)
public class InitContentUrl implements CommandLineRunner {

    private final ContentUrlRepository contentUrlRepository;
    private final PageRepository pageRepository;
    private final EventRepository eventRepository;
    private final EventTypeRepository eventTypeRepository;
    private final VenueRepository venueRepository;

    public InitContentUrl(ContentUrlRepository contentUrlRepository,
                          PageRepository pageRepository,
                          EventRepository eventRepository,
                          EventTypeRepository eventTypeRepository,
                          VenueRepository venueRepository) {
        this.contentUrlRepository = contentUrlRepository;
        this.pageRepository = pageRepository;
        this.eventRepository = eventRepository;
        this.eventTypeRepository = eventTypeRepository;
        this.venueRepository = venueRepository;
    }

    @Override
    public void run(String... args) {
        if (contentUrlRepository.count() > 0) {
            return;
        }

        String baseUrl = "https://e3069ee91d.clvaw-cdnwnd.com/301d1867f1538b3b697d798ea39d6937/";

        // ---------- PAGES (created in InitDataFaq and InitDataAbout) ----------
        Page homePage = pageRepository.findById(2).get();
        Page aboutUs = pageRepository.findById(3).get();

        // ---------- EVENT TYPES (created in InitDataEventType) ----------
        EventType wonderland = eventTypeRepository.findById(2).get();
        EventType kongFunk = eventTypeRepository.findById(3).get();

        // ---------- EVENTS (created in InitDataEvents) ----------
        Event nytaar = eventRepository.findById(1).get();

        // ---------- VENUES (created in InitDataVenue) ----------
        Venue langelinie = venueRepository.findById(3).get();

        contentUrlRepository.saveAll(List.of(
                // Om os
                new ContentUrl("Stemning fra dansegulvet", baseUrl + "200000032-ce6ecce6f0/20240323_232713.jpeg?ph=e3069ee91d", aboutUs, null, null, null),
                new ContentUrl("Fest i fuld gang", baseUrl + "200000037-91b5891b5a/700/20240323_232838.webp?ph=e3069ee91d", aboutUs, null, null, null),
                new ContentUrl("Natdisk gæster", baseUrl + "200000036-8dc0f8dc11/700/image00011.webp?ph=e3069ee91d", aboutUs, null, null, null),

                // Forside
                new ContentUrl("Natdisk på Instagram", baseUrl + "200000049-5e2105e212/700/Screenshot_20241031_204801_Instagram.webp?ph=e3069ee91d", homePage, null, null, null),

                // Event: Wonderland Nytårsfest
                new ContentUrl("Nytårsnat med Natdisk", baseUrl + "200000050-e243ae243c/700/20240101_005307.webp?ph=e3069ee91d", null, nytaar, null, null),

                // Event type: Wonderland
                new ContentUrl("Wonderland stemning", baseUrl + "200000044-59bdd59bdf/700/20241026_225501.webp?ph=e3069ee91d", null, null, wonderland, null),
                new ContentUrl("Wonderland dansegulv", baseUrl + "200000043-0fe890fe8b/700/20241027_000213.webp?ph=e3069ee91d", null, null, wonderland, null),

                // Event type: Kong Funk
                new ContentUrl("Kong Funk stemning", baseUrl + "200000035-9cb6c9cb6e/700/20241019_233125.webp?ph=e3069ee91d", null, null, kongFunk, null),

                // Venue: Langelinie Pavillonen
                new ContentUrl("Langelinie udefra", "https://i.imgur.com/ilJV7Ve.jpeg", null, null, null, langelinie),
                new ContentUrl("Festsalen", "https://i.imgur.com/4S5zb62.jpeg", null, null, null, langelinie),
                new ContentUrl("Udsigt over havnen", "https://i.imgur.com/IRcscf2.jpeg", null, null, null, langelinie)
        ));

    }
}