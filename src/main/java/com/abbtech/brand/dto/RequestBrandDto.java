package com.abbtech.brand.dto;

import lombok.Builder;
import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;

@Builder
public record RequestBrandDto(
        @NotBlank(message = "Brand name can not be empty or null") @Length(min = 2, max = 50) String name,
        String description,
        String image,
        Boolean isActive,
        Boolean isDeleted) {
}
