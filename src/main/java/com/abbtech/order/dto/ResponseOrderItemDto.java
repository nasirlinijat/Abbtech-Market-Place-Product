package com.abbtech.order.dto;

import java.math.BigDecimal;

public record ResponseOrderItemDto(
        Long id,
        Long itemId,
        String itemName,
        Integer count,
        BigDecimal price
) {
}
