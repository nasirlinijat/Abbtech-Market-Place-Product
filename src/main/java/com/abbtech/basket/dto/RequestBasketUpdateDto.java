package com.abbtech.basket.dto;

import com.abbtech.basket.model.enums.BasketStatus;
import jakarta.validation.constraints.Positive;

public record RequestBasketUpdateDto(
        @Positive Integer count,
        BasketStatus status
) {
}
