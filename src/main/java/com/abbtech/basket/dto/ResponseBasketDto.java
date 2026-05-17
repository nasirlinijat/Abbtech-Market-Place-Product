package com.abbtech.basket.dto;

import com.abbtech.basket.model.enums.BasketStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ResponseBasketDto(
        Long id,
        Long userId,
        Long itemId,
        String itemName,
        BigDecimal itemPrice,
        Integer count,
        BasketStatus status,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
