package com.abbtech.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record RequestOrderDto(
        @NotNull @Positive Long userId,
        @Positive Long paymentId,
        @NotEmpty List<@Valid RequestOrderItemDto> items
) {
}
