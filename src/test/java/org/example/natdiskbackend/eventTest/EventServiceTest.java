package org.example.natdiskbackend.eventTest;

import org.example.natdiskbackend.events.dto.EventDto;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventRepository;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.events.service.EventService;
import org.example.natdiskbackend.venue.model.Venue;
import org.example.natdiskbackend.venue.repository.VenueRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
public class EventServiceTest {
    @Mock
    EventRepository eventRepository;
    @Mock
    EventTypeRepository eventTypeRepository;
    @Mock
    VenueRepository venueRepository;
    @InjectMocks
    EventService eventService;

    private final LocalDateTime future = LocalDateTime.now().plusDays(30);

    @Test
    void create_ShouldSaveEventWithFieldsFromDto() {
        Venue venue = new Venue();
        EventType eventType = new EventType();

        when(venueRepository.findById(1)).thenReturn(Optional.of(venue));
        when(eventTypeRepository.findById(2)).thenReturn(Optional.of(eventType));

        EventDto dto = new EventDto("Wonderland Live", "Beskrivelse", future, "https://billet.dk", false, 2, 1);
        ArgumentCaptor<Event> captor = ArgumentCaptor.forClass(Event.class);

        eventService.create(dto);

        verify(eventRepository).save(captor.capture());
        Event saved = captor.getValue();
        assertEquals("Wonderland Live", saved.getTitle());
        assertEquals(future, saved.getStartTime());
        assertEquals(venue, saved.getVenue());
        assertEquals(eventType, saved.getEventType());
    }

    @Test
    void create_ShouldThrow_WhenTitleIdNull() {
        EventDto dto = new EventDto(null, "Beskrivelse", future, null, false, null, 1);

        assertThrows(IllegalArgumentException.class, () -> eventService.create(dto));
    }

    @Test
    void create_ShouldThrow_WhenTitleIsBlank() {
        EventDto dto = new EventDto("  ", "Beskrivelse", future, null, false, null, 1);

        assertThrows(IllegalArgumentException.class, () -> eventService.create(dto));
    }

    @Test
    void create_ShouldThrow_WhenStartTimeIsInThePast() {
        EventDto dto = new EventDto("Test", "Beskrivelse", LocalDateTime.now().minusDays(1), null, false, null, 1);

        assertThrows(IllegalArgumentException.class, () -> eventService.create(dto));
    }

    @Test
    void create_ShouldThrow_WhenVenueIdIsNull() {
        EventDto dto = new EventDto("Test", "Beskrivelse", future, null, false, null, null);

        assertThrows(IllegalArgumentException.class, () -> eventService.create(dto));
    }

    @Test
    void create_ShouldThrow_WhenVenueIdIsUnknown() {
        when(venueRepository.findById(99)).thenReturn(Optional.empty());
        EventDto dto = new EventDto("Test", "Beskrivelse", future, null, false, null, 99);

        assertThrows(IllegalArgumentException.class, () -> eventService.create(dto));
        verify(eventRepository, never()).save(any(Event.class));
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
        Venue venue = new Venue();

        when(eventRepository.findById(1)).thenReturn(Optional.of(existing));
        when(eventRepository.save(existing)).thenReturn(existing);

        when(eventRepository.findById(1)).thenReturn(Optional.of(existing));
        when(venueRepository.findById(1)).thenReturn(Optional.of(venue));
        when(eventRepository.save(existing)).thenReturn(existing);
        EventDto dto = new EventDto("Ny titel", "Vi er færdige med at teste", future, null, false, null, 1);

        Event result = eventService.update(1, dto);

        assertEquals("Ny titel", result.getTitle());
        assertEquals("Vi er færdige med at teste", result.getDescription());
        assertNull(result.getEventType());
        verify(eventRepository).save(existing);

    }

    @Test
    void deleteEvent_ShouldDeleteEvent() {
        when(eventRepository.existsById(1)).thenReturn(true);

        eventService.deleteEvent(1);

        verify(eventRepository).deleteById(1);
    }
}
