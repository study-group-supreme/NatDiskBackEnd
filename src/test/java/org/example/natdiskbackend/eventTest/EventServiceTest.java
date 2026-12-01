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

import static org.mockito.ArgumentMatchers.any;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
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
    void createEvent_createsEvent(){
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






}
