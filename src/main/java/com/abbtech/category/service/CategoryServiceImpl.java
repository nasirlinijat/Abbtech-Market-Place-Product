package com.abbtech.category.service;

import com.abbtech.category.dto.RequestCategoryDto;
import com.abbtech.category.dto.ResponseCategoryDto;
import com.abbtech.common.exception.MarketPlaceErrorEnum;
import com.abbtech.common.exception.MarketPlaceException;
import com.abbtech.category.model.Category;
import com.abbtech.common.enums.SortDirectionEnum;
import com.abbtech.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public Page<ResponseCategoryDto> getAll(int pageNumber,
                                            int pageSize,
                                            SortDirectionEnum sortDirection,
                                            String sortField) {

        Sort sort = Sort.by(Sort.Direction.valueOf(sortDirection.name()), sortField);

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        Page<Category> categories = categoryRepository.findAll(pageable);

        return categories.map(this::mapToResponse);
    }

    @Override
    public ResponseCategoryDto getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.CATEGORY_NOT_FOUND));

        return mapToResponse(category);
    }

    @Override
    public List<ResponseCategoryDto> getByParentId(Integer parentId) {
        return categoryRepository.findByParentId(parentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ResponseCategoryDto add(RequestCategoryDto request) {
        Category category = new Category();
        category.setName(request.name());
        category.setDescription(request.description());
        category.setImage(request.image());
        category.setParentId(request.parentId());
        category.setCategoryOrder(request.categoryOrder());
        category.setIsActive(true);
        category.setIsDeleted(false);

        Category savedCategory = categoryRepository.save(category);
        return mapToResponse(savedCategory);
    }

    @Override
    public void saveAll(List<RequestCategoryDto> request) {
        List<Category> categories = request.stream()
                .map(item -> {
                    Category category = new Category();
                    category.setName(item.name());
                    category.setDescription(item.description());
                    category.setImage(item.image());
                    category.setParentId(item.parentId());
                    category.setCategoryOrder(item.categoryOrder());
                    category.setIsActive(true);
                    category.setIsDeleted(false);
                    return category;
                })
                .toList();

        categoryRepository.saveAll(categories);
    }

    @Override
    public ResponseCategoryDto updateByName(String name, RequestCategoryDto request) {
        Category category = categoryRepository.findByName(name)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.CATEGORY_NOT_FOUND));

        category.setName(request.name());
        category.setDescription(request.description());
        category.setImage(request.image());
        category.setParentId(request.parentId());
        category.setCategoryOrder(request.categoryOrder());

        Category updatedCategory = categoryRepository.save(category);
        return mapToResponse(updatedCategory);
    }

    @Override
    public ResponseCategoryDto partialUpdateByName(String name, String categoryDescription) {
        Category category = categoryRepository.findByName(name)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.CATEGORY_NOT_FOUND));

        category.setDescription(categoryDescription);

        Category updatedCategory = categoryRepository.save(category);
        return mapToResponse(updatedCategory);
    }

    @Override
    public void deleteById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.CATEGORY_NOT_FOUND));

        categoryRepository.delete(category);
    }

    private ResponseCategoryDto mapToResponse(Category category) {
        ResponseCategoryDto response = ResponseCategoryDto.builder()
                        .id(category.getId())
                                .name(category.getName())
                                        .description(category.getDescription())
                                                .image(category.getImage())
                                                        .parentId(category.getParentId())
                                                                .categoryOrder(category.getCategoryOrder())
                                                                        .build();

        return response;
    }
}
