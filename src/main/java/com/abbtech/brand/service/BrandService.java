package com.abbtech.brand.service;

import com.abbtech.brand.dto.RequestBrandDto;
import com.abbtech.brand.dto.RequestBrandItemDto;
import com.abbtech.brand.dto.ResponseBrandDto;
import com.abbtech.item.dto.RequestItemDto;
import com.abbtech.item.dto.ResponseItemDto;
import com.abbtech.common.enums.SortDirectionEnum;
import org.springframework.data.domain.Page;

import java.util.List;

 public interface BrandService {

     Page<ResponseBrandDto> getAll(int pageNumber, int pageSize,
                                   SortDirectionEnum sortDirectionEnum,
                                   String sortField);

     ResponseBrandDto getById(Long id);
    ResponseBrandDto add(RequestBrandDto request);
    ResponseBrandDto updateById(Long id, RequestBrandDto request);
    void deleteById(Long id);

    List<ResponseItemDto> getItemsByBrand(Long brandId);

     void saveBrandAndItems(RequestBrandItemDto request);

     void saveAll(List<RequestBrandDto> request);
     void updateBrandItems(Long id, List<RequestItemDto> request);

 }
