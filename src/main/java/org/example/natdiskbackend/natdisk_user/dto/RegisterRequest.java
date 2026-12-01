package org.example.natdiskbackend.natdisk_user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @NotNull String username,
        @NotBlank @NotNull @Size(min = 8, max = 72) String password
) {
}
