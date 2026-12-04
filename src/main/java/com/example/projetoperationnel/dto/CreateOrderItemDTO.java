package com.example.projetoperationnel.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateOrderItemDTO(
        @NotNull Long productId,
        @NotNull @Positive Integer quantity
) {}
