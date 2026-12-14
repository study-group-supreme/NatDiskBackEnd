package org.example.natdiskbackend.events.dto;

public record EventTypeDto(
        String title, // required
        String description, // required
        String playlistUrl

) {
}
