package com.abbtech.category.dto;

import lombok.Builder;

@Builder
public record RequestCategoryDto (
        String name,
        String description,
        String image,
        Integer parentId,
        Integer categoryOrder
){}
