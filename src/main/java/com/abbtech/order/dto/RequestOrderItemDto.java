package com.abbtech.order.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RequestOrderItemDto(
        @NotNull @Positive Long itemId,
        @NotNull @Positive Integer count
) {
}
