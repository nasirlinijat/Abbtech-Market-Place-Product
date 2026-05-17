package com.abbtech.category.controller;

import com.abbtech.category.dto.RequestCategoryDto;

import com.abbtech.category.dto.ResponseCategoryDto;
import com.abbtech.category.service.CategoryService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@Validated
public class CategoryController {

      private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/{id}")
    public ResponseCategoryDto getById(@PathVariable @Positive Long id) {
        return categoryService.getById(id);
    }

    @GetMapping("/filter")
    public List<ResponseCategoryDto> getByParentId(@RequestParam Integer parentId) {
        return categoryService.getByParentId(parentId);
    }

    @PostMapping
    public ResponseCategoryDto add(@Valid @RequestBody RequestCategoryDto request) {
        return categoryService.add(request);
    }

    @PostMapping("/all")
    @ResponseStatus(HttpStatus.CREATED)
    public void saveAll(@RequestBody List<@Valid RequestCategoryDto> request) {
        categoryService.saveAll(request);
    }

    @PutMapping("/{name}")
    public ResponseCategoryDto updateByName(
            @PathVariable String name,
            @Valid @RequestBody RequestCategoryDto request
    ) {
        return categoryService.updateByName(name, request);
    }

    @PatchMapping("/{name}")
    public ResponseCategoryDto partialUpdateByName(
            @PathVariable String name,
            @RequestParam String categoryDescription
    ) {
        return categoryService.partialUpdateByName(name, categoryDescription);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable @Positive Long id) {
        categoryService.deleteById(id);
    }
}
