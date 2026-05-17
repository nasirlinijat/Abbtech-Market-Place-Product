package com.abbtech.category.service;

import com.abbtech.category.dto.RequestCategoryDto;
import com.abbtech.category.dto.ResponseCategoryDto;
import com.abbtech.common.enums.SortDirectionEnum;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CategoryService {

   Page<ResponseCategoryDto> getAll(
           int pageNumber,
           int pageSize,
           SortDirectionEnum sortDirection,
           String sortField
   );
    ResponseCategoryDto getById(Long id);

    List<ResponseCategoryDto> getByParentId(Integer parentId);

    ResponseCategoryDto add(RequestCategoryDto request);

    void saveAll(List<RequestCategoryDto> request);

    ResponseCategoryDto updateByName(String name, RequestCategoryDto request);

    ResponseCategoryDto partialUpdateByName(String name, String categoryDescription);

    void deleteById(Long id);
}