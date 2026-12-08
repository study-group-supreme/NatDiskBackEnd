package org.example.natdiskbackend.eventTest;

import org.example.natdiskbackend.events.dto.EventTypeDto;
import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.events.service.EventTypeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class EventTypeServiceTest {
    @Mock
    EventTypeRepository eventTypeRepository;
    @InjectMocks
    EventTypeService eventTypeService;


    @Test
    void createEventType_ShouldSaveEventTypeWithFieldsFronDto() {
        EventTypeDto dto = new EventTypeDto("test", "tester123", "https://test.com");
        ArgumentCaptor<EventType> captor = ArgumentCaptor.forClass(EventType.class);

        eventTypeService.createEventType(dto);

        verify(eventTypeRepository).save(captor.capture());
        EventType saved = captor.getValue();
        assertEquals("test", saved.getTitle());
        assertEquals("tester123", saved.getDescription());
        assertEquals("https://test.com", saved.getPlaylistUrl());
    }

    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenTitleIsNull() {
        EventTypeDto dto = new EventTypeDto(null, "tester123", "https://test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(dto));
    }

    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenTitleIsBlank() {
        EventTypeDto dto = new EventTypeDto("", "tester123", "https://test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(dto));
    }

    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenDescriptionIsNull() {
        EventTypeDto dto = new EventTypeDto("test", null, "https://test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(dto));
    }

    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenDescriptionIsBlank() {
        EventTypeDto dto = new EventTypeDto("test", "", "https://test.com");

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(dto));
    }

    @Test
    void createEventType_ThrowsIllegalArgumentException_WhenTitleAlreadyExists() {
        EventTypeDto dto = new EventTypeDto("Wonderland", "test123", null);

        when(eventTypeRepository.existsByTitleIgnoreCase("Wonderland")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> eventTypeService.createEventType(dto));
        verify(eventTypeRepository, never()).save(any(EventType.class));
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
