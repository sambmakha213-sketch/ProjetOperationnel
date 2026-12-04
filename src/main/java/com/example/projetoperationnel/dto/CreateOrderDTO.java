package com.example.projetoperationnel.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CreateOrderDTO(
        @NotNull Long clientId,
        @NotEmpty @Valid List<CreateOrderItemDTO> items
) {}
