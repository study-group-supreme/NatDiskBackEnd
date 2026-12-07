package org.example.natdiskbackend.newsletter.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record NewsletterReceiverRequest(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String zip,
       String phone
) {
}
