package com.abbtech.category.dto;

import lombok.Builder;

@Builder
public record ResponseCategoryDto(Long id,
        String name,
        String description,
        String image,
        Integer parentId,
        Integer categoryOrder

){ }
