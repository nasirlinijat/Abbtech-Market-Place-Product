package com.abbtech.brand.dto;

import com.abbtech.item.dto.RequestItemDto;
import lombok.Builder;

import java.util.List;

@Builder
public record RequestBrandItemDto(String name,
                                  String description,
                                  String image,
                                  Boolean isActive,
                                  Boolean isDeleted,
                                  List<RequestItemDto> items) {
}
