package org.example.natdiskbackend.eventTest;

import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.events.service.EventTypeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
public class EventTypeServiceTest {
    @Mock
    EventTypeRepository eventTypeRepository;
    @InjectMocks
    EventTypeService eventTypeService;


    @Test
    void createEventType_shouldCreateNewEventType(){
        EventType eventType = new EventType();
        eventType.setTitle("test");
        eventType.setDescription("tester123");
        eventType.setPlaylistUrl("test.com");

        when(eventTypeRepository.save(eventType)).thenReturn(eventType);

        EventType result = eventTypeService.createEventType(eventType);

        assertEquals(result, eventType);
        verify(eventTypeRepository).save(eventType);
    }
    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenTitleIsNull(){
        EventType eventType = new EventType();
        eventType.setTitle(null);
        eventType.setDescription("tester123");
        eventType.setPlaylistUrl("test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(eventType));
    }
    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenTitleIsBlank(){
        EventType eventType = new EventType();
        eventType.setTitle("");
        eventType.setDescription("tester123");
        eventType.setPlaylistUrl("test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(eventType));
    }
    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenDescriptionIsNull(){
        EventType eventType = new EventType();
        eventType.setTitle("test");
        eventType.setDescription(null);
        eventType.setPlaylistUrl("test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(eventType));
    }
    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenDescriptionIsBlank(){
        EventType eventType = new EventType();
        eventType.setTitle("test");
        eventType.setDescription("");
        eventType.setPlaylistUrl("test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(eventType));
    }

    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenTitleAlreadyExists() {
        EventType eventType = new EventType();
        eventType.setTitle("Wonderland");
        eventType.setDescription("test123");

        when(eventTypeRepository.existsByTitleIgnoreCase("Wonderland")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(eventType));
        verify(eventTypeRepository, never()).save(eventType);
    }

    @Test
    void getEventTypeById_ShouldReturnEventType_WhenIdExists() {
        EventType eventType = new EventType();
        eventType.setTitle("Wonderland");

        when(eventTypeRepository.findById(1)).thenReturn(Optional.of(eventType));

        EventType result = eventTypeService.getEventTypeById(1);

        assertEquals(eventType, result);
    }

    @Test
    void getEventTypeById_ShouldThrow_WhenIdDoesNotExist() {
        when(eventTypeRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.getEventTypeById(99));
    }


}
