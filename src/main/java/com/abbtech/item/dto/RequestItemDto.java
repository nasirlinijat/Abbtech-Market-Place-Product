package com.abbtech.item.dto;

import lombok.Builder;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Builder
public record RequestItemDto(
        String name,
        BigDecimal price,
        String image,
        String description,
        @NotNull @Positive Long brandId,
        @NotNull @Positive Long categoryId
) {
}
