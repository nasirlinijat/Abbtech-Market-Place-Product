package com.abbtech.basket.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RequestBasketDto(
        @NotNull @Positive Long userId,
        @NotNull @Positive Long itemId,
        @NotNull @Positive Integer count
) {
}
