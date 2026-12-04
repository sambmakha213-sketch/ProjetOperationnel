package com.example.projetoperationnel.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateClientDTO(
        @NotBlank String firstname,
        @NotBlank String lastname,
        @NotBlank @Email String email
) {}
