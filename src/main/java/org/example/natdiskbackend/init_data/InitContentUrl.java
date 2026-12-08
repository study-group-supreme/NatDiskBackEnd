package org.example.natdiskbackend.init_data;

import org.example.natdiskbackend.content_url.model.ContentUrl;
import org.example.natdiskbackend.content_url.repository.ContentUrlRepository;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.pages.model.Page;
import org.example.natdiskbackend.pages.repository.PageRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Order(5)
public class InitContentUrl implements CommandLineRunner {

    private final ContentUrlRepository contentUrlRepository;
    private final PageRepository pageRepository;
    private final EventRepository eventRepository;

    public InitContentUrl(ContentUrlRepository contentUrlRepository,
                              PageRepository pageRepository,
                              EventRepository eventRepository) {
        this.contentUrlRepository = contentUrlRepository;
        this.pageRepository = pageRepository;
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(String... args) {
        if (contentUrlRepository.count() > 0) {
            return;
        }

        Page page = pageRepository.findById(3).orElse(null);
        Event event = eventRepository.findById(1).orElse(null);
        if (page == null || event == null) {
            return;   // nothing to link the pictures to yet
        }

        contentUrlRepository.saveAll(List.of(
                new ContentUrl("Stemning fra dansegulvet", "https://picsum.photos/id/1059/800/600", page, null, null),
                new ContentUrl("Publikum til koncert", "https://picsum.photos/id/1050/800/600", page, null, null),
                new ContentUrl("Lys over scenen", "https://picsum.photos/id/1082/800/600", page, null, null),
                new ContentUrl("Eventplakat", "https://placehold.co/600x800?text=Eventplakat", null, event, null),
                new ContentUrl("Billede fra sidste event", "https://picsum.photos/id/1011/800/600", null, event, null),
                new ContentUrl("Både side og event", "https://picsum.photos/id/1015/800/600", page, event, null)
        ));
    }
}