package com.abbtech.brand.dto;

import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record ResponseBrandDto(
        Long id,
        String name,
        String description,
        String image,
        Boolean isActive,
        Boolean isDeleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt) {
}
