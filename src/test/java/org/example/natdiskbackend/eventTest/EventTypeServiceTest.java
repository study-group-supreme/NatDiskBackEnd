package org.example.natdiskbackend.eventTest;

import org.example.natdiskbackend.events.model.EventType;
import org.example.natdiskbackend.events.repository.EventTypeRepository;
import org.example.natdiskbackend.events.service.EventTypeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
