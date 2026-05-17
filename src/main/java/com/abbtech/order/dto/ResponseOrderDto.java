package com.abbtech.order.dto;

import com.abbtech.order.model.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record ResponseOrderDto(
        Long id,
        Long userId,
        Long paymentId,
        OrderStatus status,
        BigDecimal totalAmount,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<ResponseOrderItemDto> items
) {
}
