package com.abbtech.item.controller;

import com.abbtech.item.dto.RequestItemDto;

import com.abbtech.item.dto.ResponseItemDto;
import com.abbtech.common.enums.SortDirectionEnum;
import com.abbtech.item.service.ItemService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping( "/items")
@Validated
public class ItemController {

     private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @GetMapping
    public Page<ResponseItemDto> getAll(
            @RequestParam(value = "pageNumber", required = false, defaultValue = "0") int pageNumber,
            @RequestParam(value = "pageSize", required = false, defaultValue = "3") int pageSize,
            @RequestParam(value = "sortField", required = false, defaultValue = "id") String sortField,
            @RequestParam(value = "sortDirection", required = false, defaultValue = "ASC") String sortDirection
    ) {
        return itemService.getAll(
                pageNumber,
                pageSize,
                sortField,
                SortDirectionEnum.valueOf(sortDirection.toUpperCase())
        );
    }

    @GetMapping("/{id}")
    public ResponseItemDto getByName(@PathVariable @Positive Long id) {
        return itemService.getById(id);
    }

    @GetMapping("/filter")
    public List<ResponseItemDto> getPriceRange(@RequestParam double min, @RequestParam double max) {
        return itemService.getPriceRange(min, max);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseItemDto add(@Valid @RequestBody RequestItemDto request) {
        return itemService.add(request);
    }

    @PostMapping("/all")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveAll(@RequestBody List<@Valid RequestItemDto> request) {
        itemService.saveAll(request);
    }

    @PutMapping("/{name}")
    public ResponseItemDto updateByName(@PathVariable String name, @Valid @RequestBody RequestItemDto request) {
        return itemService.updateByName(name, request);
    }

    @PatchMapping("/{name}")
    public ResponseItemDto partialUpdateByName(@PathVariable String name, @RequestParam String itemDescription) {

        return itemService.partialUpdateByName(name, itemDescription);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable @Positive Long id) {
        itemService.deleteById(id);
    }

}

