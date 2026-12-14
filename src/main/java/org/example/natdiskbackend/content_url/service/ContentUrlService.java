package org.example.natdiskbackend.content_url.service;

import org.example.natdiskbackend.content_url.dto.ContentUrlDto;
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
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContentUrlService {
    private final ContentUrlRepository contentUrlRepository;
    private final PageRepository pageRepository;
    private final EventRepository eventRepository;
    private final EventTypeRepository eventTypeRepository;
    private final VenueRepository venueRepository;

    public ContentUrlService(ContentUrlRepository contentUrlRepository, PageRepository pageRepository, EventRepository eventRepository, EventTypeRepository eventTypeRepository, VenueRepository venueRepository) {
        this.contentUrlRepository = contentUrlRepository;
        this.pageRepository = pageRepository;
        this.eventRepository = eventRepository;
        this.eventTypeRepository = eventTypeRepository;
        this.venueRepository = venueRepository;
    }

    public ContentUrl create(ContentUrlDto dto) {
        validateDto(dto);
        ContentUrl contentUrl = new ContentUrl();
        if (dto.eventId() != null) {
            contentUrl.setEvent(getEvent(dto.eventId()));
        }

        if (dto.pageId() != null) {
            contentUrl.setPage(getPage(dto.pageId()));
        }

        if (dto.eventTypeId() != null){
            contentUrl.setEventType(getEventType(dto.eventTypeId()));
        }

        if(dto.venueId() != null){
            contentUrl.setVenue(getVenue(dto.venueId()));
        }

        contentUrl.setTitle(dto.title());
        contentUrl.setContentUrl(dto.contentUrl());

        return contentUrlRepository.save(contentUrl);
    }

    //Helper method to get Event
    private Event getEvent(Integer id) {
        Optional<Event> foundEvent = eventRepository.findById(id);

        if (foundEvent.isEmpty()) {
            throw new IllegalArgumentException("Unknown event-id: " + id);
        }

        return foundEvent.get();
    }

    //Helper method to get page
    private Page getPage(Integer id) {
        Optional<Page> foundPage = pageRepository.findById(id);

        if (foundPage.isEmpty()) {
            throw new IllegalArgumentException("Unknown page-id: " + id);
        }

        return foundPage.get();
    }

    //Helper method to get an eventType
    private EventType getEventType(Integer id) {
        Optional<EventType> foundEventType = eventTypeRepository.findById(id);

        if (foundEventType.isEmpty()) {
            throw new IllegalArgumentException("Unknown event-type-id: " + id);
        }

        return foundEventType.get();
    }

    //Helper method to get a venue
    private Venue getVenue(Integer id){
        Optional<Venue> foundVenue = venueRepository.findById(id);

        if (foundVenue.isEmpty()){
            throw new IllegalArgumentException("Unknown venue-id: " + id);
        }

        return foundVenue.get();
    }

    //Validation for the dto
    private void validateDto(ContentUrlDto dto) {
        if (dto.title() == null || dto.title().isBlank()) {
            throw new IllegalArgumentException("A title is required");
        }
        if (dto.contentUrl() == null || dto.contentUrl().isBlank()) {
            throw new IllegalArgumentException("Must contain a url for some content");
        }
        if (dto.eventId() == null && dto.pageId() == null && dto.eventTypeId() == null && dto.venueId() == null) {
            throw new IllegalArgumentException("Content must be linked to either a page, an event, a venue or an event type");
        }
    }

    public List<ContentUrl> getAllContentForEvent(Integer eventId) {
        return contentUrlRepository.findByEvent_id(eventId);
    }

    public List<ContentUrl> getAllContentForPage(Integer pageId) {
        return contentUrlRepository.findByPage_id(pageId);
    }

    public List<ContentUrl> getAllContentForEventType(Integer eventTypeId) {
        return contentUrlRepository.findByEventType_id(eventTypeId);
    }

    public List<ContentUrl> getAllContentForVenue(Integer venueId){
        return contentUrlRepository.findByVenue_id(venueId);
    }

    public void delete(Integer id) {
        if (!contentUrlRepository.existsById(id)) {
            throw new IllegalArgumentException("Content with id: " + id + " doesn't exist");
        }
        contentUrlRepository.deleteById(id);
    }
}
