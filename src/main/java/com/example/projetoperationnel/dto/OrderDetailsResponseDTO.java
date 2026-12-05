
package com.example.projetoperationnel.dto;

import java.math.BigDecimal;

public record OrderDetailsResponseDTO(
        Long detailId,
        Long orderId,
        String clientName,
        String productName,
        BigDecimal prix,
        Integer quantite
) {}
