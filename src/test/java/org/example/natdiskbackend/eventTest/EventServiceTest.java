package org.example.natdiskbackend.eventTest;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.events.service.EventService;
import org.example.natdiskbackend.venue.model.Venue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;


@ExtendWith(MockitoExtension.class)
public class EventServiceTest {
    @Mock
    EventRepository eventRepository;
    @InjectMocks
    EventService eventService;

    @Test
    void createEvent_createsEvent() {
        Event event = new Event();
        event.setDescription("123");
        event.setEventType(new EventType());
        event.setSoldOut(false);
        event.setStartTime(LocalDateTime.parse("2027-12-12T12:12"));
        event.setTicketLink("1231231");
        event.setTitle("1231231");
        event.setVenue(new Venue());

        when(eventRepository.save(event)).thenReturn(event);
        Event result = eventService.createEvent(event);
        assertEquals(event, result);
        verify(eventRepository).save(event);
    }

    @Test
    void createEvent_ThrowsIllegalArgumentException_WhenTitleIsNull() {
        Event event = new Event();
        event.setDescription("123");
        event.setEventType(new EventType());
        event.setSoldOut(false);
        event.setStartTime(LocalDateTime.parse("2027-12-12T12:12"));
        event.setTicketLink("1231231");
        event.setTitle(null);
        event.setVenue(new Venue());

        assertThrows(IllegalArgumentException.class, () -> eventService.createEvent(event));
    }

    @Test
    void createEvent_ThrowsIllegalArgumentException_WhenTitleIsBlank() {
        Event event = new Event();
        event.setDescription("123");
        event.setEventType(new EventType());
        event.setSoldOut(false);
        event.setStartTime(LocalDateTime.parse("2027-12-12T12:12"));
        event.setTicketLink("1231231");
        event.setTitle("");
        event.setVenue(new Venue());

        assertThrows(IllegalArgumentException.class, () -> eventService.createEvent(event));
    }

    @Test
    void createEvent_ThrowsIllegalArgumentException_WhenGetStartTimeIsNotInTheFuture() {
        Event event = new Event();
        event.setDescription("123");
        event.setEventType(new EventType());
        event.setSoldOut(false);
        event.setStartTime(LocalDateTime.parse("2025-12-12T12:12"));
        event.setTicketLink("1231231");
        event.setTitle("123123");
        event.setVenue(new Venue());

        assertThrows(IllegalArgumentException.class, () -> eventService.createEvent(event));

    }

    @Test
    void createEvent_ThrowsIllegalArgumentException_WhenVenueIsNull() {
        Event event = new Event();
        event.setDescription("123");
        event.setEventType(new EventType());
        event.setSoldOut(false);
        event.setStartTime(LocalDateTime.parse("2027-12-12T12:12"));
        event.setTicketLink("1231231");
        event.setTitle("1231232");
        event.setVenue(null);

        assertThrows(IllegalArgumentException.class, () -> eventService.createEvent(event));
    }

    @Test
    void getAllEvents_ShouldFindAllEvents() {
        List<Event> events = List.of(
                new Event(),
                new Event());

        when(eventRepository.findAll()).thenReturn(events);

        List<Event> result = eventService.getAllEvents();

        assertEquals(2, result.size());
        assertEquals(events, result);
        verify(eventRepository).findAll();
    }

    @Test
    void updateEvent_ShouldSaveChangesToEvent() {

        Event existing = new Event();
        existing.setTitle("Testeren");
        existing.setDescription("Vi tester");
        existing.setStartTime(LocalDateTime.now().plusDays(30));
        existing.setVenue(new Venue());

        when(eventRepository.findById(1)).thenReturn(Optional.of(existing));
        when(eventRepository.save(existing)).thenReturn(existing);

        Event updated = new Event();
        updated.setTitle("Ny titel");
        updated.setDescription("Vi er færdige med at teste");
        updated.setStartTime(LocalDateTime.now().plusDays(30));
        updated.setVenue(new Venue());

        Event result = eventService.updateEvent(1, updated);

        assertEquals("Ny titel", result.getTitle());
        assertEquals("Vi er færdige med at teste", result.getDescription());
        verify(eventRepository).save(existing);

    }
}
