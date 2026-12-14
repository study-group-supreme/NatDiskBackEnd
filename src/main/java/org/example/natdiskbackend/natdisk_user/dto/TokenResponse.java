package org.example.natdiskbackend.natdisk_user.dto;

public record TokenResponse(
        String accessToken,
        String tokenType,
        long expiresIn
) {
}
