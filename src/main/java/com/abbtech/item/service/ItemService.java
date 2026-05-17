package com.abbtech.item.service;

import com.abbtech.item.dto.RequestItemDto;
import com.abbtech.item.dto.ResponseItemDto;
import com.abbtech.common.enums.SortDirectionEnum;
import org.springframework.data.domain.Page;

import java.util.List;

 public interface ItemService {
    ResponseItemDto add(RequestItemDto request);

    void saveAll(List<RequestItemDto> request);

    Page<ResponseItemDto> getAll(int pageNumber,
                                 int pageSize,
                                 String sortField,
                                 SortDirectionEnum sortDirectionEnum);
    ResponseItemDto getById(Long id);

    void deleteById(Long id);

    ResponseItemDto updateByName(String name, RequestItemDto requestItemDto);

    List<ResponseItemDto> getPriceRange(double min, double max);

    ResponseItemDto partialUpdateByName(String name, String itemDescription);
}

