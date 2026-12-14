package org.example.natdiskbackend.events.dto;

import java.time.LocalDateTime;

public record EventDto(
        String title, //required
        String description,
        LocalDateTime startTime, //required
        String ticketLink,
        Boolean isSoldOut,
        Integer eventTypeId,
        Integer venueId //required
) {
}
