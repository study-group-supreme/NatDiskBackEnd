package org.example.natdiskbackend.content_url.dto;

public record ContentUrlDto(
        String title,
        String contentUrl,
        Integer pageId,
        Integer eventId,
        Integer eventTypeId,
        Integer venueId
) {
}
