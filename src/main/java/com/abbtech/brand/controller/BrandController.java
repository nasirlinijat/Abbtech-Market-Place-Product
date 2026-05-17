package com.abbtech.brand.controller;

import com.abbtech.brand.dto.RequestBrandDto;

import com.abbtech.brand.dto.ResponseBrandDto;
import com.abbtech.item.dto.ResponseItemDto;
import com.abbtech.common.enums.SortDirectionEnum;
import com.abbtech.brand.service.BrandService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/brands")
@Slf4j
@Validated

public class BrandController {

    private final BrandService brandService;

    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    @PostMapping("/all")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveAll(@RequestBody List<@Valid RequestBrandDto> request) {
        brandService.saveAll(request);
    }

    @GetMapping
    public Page<ResponseBrandDto> getAll(@RequestParam(value = "pageNumber", required = false, defaultValue = "0") int pageNumber
            , @RequestParam(value = "pageSize", required = false, defaultValue = "3") int pageSize
            , @RequestParam(value = "sortDirection", required = false, defaultValue = "ASC") String sortDirection
            , @RequestParam(value = "sortField", required = false, defaultValue = "id") String sortField) {

        log.debug("pageNumber: {}, pageSize: {}, sortDirection: {}, sortField: {}", pageNumber, pageSize, sortDirection, sortField);

        return brandService.getAll(pageNumber, pageSize, SortDirectionEnum.valueOf(sortDirection.toUpperCase()), sortField);
    }

    @GetMapping("/{id}")
    public ResponseBrandDto getById(@PathVariable @Positive Long id) {
        return brandService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseBrandDto add(@Valid @RequestBody RequestBrandDto request) {
        return brandService.add(request);
    }

    @PutMapping("/{id}")
    public ResponseBrandDto updateById(@PathVariable @Positive Long id, @Valid @RequestBody RequestBrandDto request) {
        return brandService.updateById(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable @Positive Long id) {
        brandService.deleteById(id);
    }

    @GetMapping("/{id}/items")
    public List<ResponseItemDto> getItemsByBrand(@PathVariable @Positive Long id) {
        return brandService.getItemsByBrand(id);
    }
}
