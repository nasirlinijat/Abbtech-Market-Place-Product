package com.abbtech.brand.service;

import com.abbtech.brand.dto.RequestBrandDto;
import com.abbtech.brand.dto.RequestBrandItemDto;
import com.abbtech.brand.dto.ResponseBrandDto;
import com.abbtech.item.dto.RequestItemDto;
import com.abbtech.item.dto.ResponseItemDto;
import com.abbtech.common.exception.MarketPlaceErrorEnum;
import com.abbtech.common.exception.MarketPlaceException;
import com.abbtech.brand.model.Brand;
import com.abbtech.item.model.Item;
import com.abbtech.common.enums.SortDirectionEnum;
import com.abbtech.brand.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j

 public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    @Override
    @Transactional(readOnly = true)
    public Page<ResponseBrandDto> getAll(int pageNumber, int pageSize, SortDirectionEnum sortDirectionEnum, String sortField) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirectionEnum.toString()), sortField);
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        var pageBrands = brandRepository.findAll(pageable);
        log.debug("Page result returned: {}", pageable);

        return pageBrands.map(this::toResponseDto);

    }

    @Override
    @Transactional(readOnly = true)
    public ResponseBrandDto getById(Long id) {
        return toResponseDto(findBrandByIdOrThrow(id));
    }

    @Override
    @Transactional
    public ResponseBrandDto add(RequestBrandDto request) {
        Brand brand = toBrand(request);
        return toResponseDto(brandRepository.save(brand));
    }

    @Override
    @Transactional
    public ResponseBrandDto updateById(Long id, RequestBrandDto request) {
        Brand existingBrand = findBrandByIdOrThrow(id);
        existingBrand.setName(request.name());
        existingBrand.setDescription(request.description());
        existingBrand.setImage(request.image());
        existingBrand.setIsActive(request.isActive() == null ? existingBrand.getIsActive() : request.isActive());
        existingBrand.setIsDeleted(request.isDeleted() == null ? existingBrand.getIsDeleted() : request.isDeleted());
        return toResponseDto(brandRepository.save(existingBrand));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Brand brand = findBrandByIdOrThrow(id);
        brandRepository.delete(brand);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseItemDto> getItemsByBrand(Long brandId) {
        Brand brand = findBrandByIdOrThrow(brandId);
        return brand.getItems()
                .stream()
                .map(this::toItemResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public void saveBrandAndItems(RequestBrandItemDto request) {

        Brand brand = new Brand();
        brand.setName(request.name());
        brand.setDescription(request.description());
        brand.setImage(request.image());
        brand.setIsActive(request.isActive() == null ? true : request.isActive());
        brand.setIsDeleted(request.isDeleted() == null ? false : request.isDeleted());

        var items = request.items().stream()
                .map(item -> {
                    Item newItem = new Item();
                    newItem.setName(item.name());
                    newItem.setPrice(item.price());
                    newItem.setImage(item.image());
                    newItem.setDescription(item.description());
                    newItem.setIsActive(true);
                    newItem.setIsDeleted(false);
                    newItem.setBrand(brand);
                    return newItem;
                }).toList();
        brand.setItems(items);

        brandRepository.save(brand);
    }

    @Override
    @Transactional
    public void saveAll(List<RequestBrandDto> request) {
        List<Brand> brands = request.stream()
                .map(dto -> {
                    Brand brand = new Brand();
                    brand.setName(dto.name());
                    brand.setDescription(dto.description());
                    brand.setImage(dto.image());

                    if (brand.getIsActive() == null) {
                        brand.setIsActive(true);
                    }

                    if (brand.getIsDeleted() == null) {
                        brand.setIsDeleted(false);
                    }

                    return brand;
                })
                .toList();

        brandRepository.saveAll(brands);
    }

    @Override
    @Transactional
    public void updateBrandItems(Long id, List<RequestItemDto> items) {
        var brand=brandRepository.findById(id).orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.BRAND_NOT_FOUND));
        for(Item existingItem : brand.getItems()) {
            existingItem.setBrand(null);
        }
        brand.getItems().clear();
        for (RequestItemDto item :items) {
            Item newItem = new Item();
            newItem.setName(item.name());
            newItem.setPrice(item.price());
            newItem.setImage(item.image());
            newItem.setDescription(item.description());
            newItem.setIsActive(true);
            newItem.setIsDeleted(false);
            newItem.setBrand(brand);
            brand.getItems().add(newItem);
        }
        brandRepository.save(brand);

    }

    private Brand findBrandByIdOrThrow(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.BRAND_NOT_FOUND));
    }

    private Brand toBrand(RequestBrandDto request) {
        Brand brand = new Brand();
        brand.setName(request.name());
        brand.setDescription(request.description());
        brand.setImage(request.image());
        brand.setIsActive(request.isActive() == null ? true : request.isActive());
        brand.setIsDeleted(request.isDeleted() == null ? false : request.isDeleted());
        return brand;
    }

    private ResponseItemDto toItemResponseDto(Item item) {
        return new ResponseItemDto(
                item.getId(),
                item.getName(),
                item.getPrice(),
                item.getImage(),
                item.getDescription()
        );
    }

    private ResponseBrandDto toResponseDto(Brand brand) {
        return new ResponseBrandDto(
                brand.getId(),
                brand.getName(),
                brand.getDescription(),
                brand.getImage(),
                brand.getIsActive(),
                brand.getIsDeleted(),
                brand.getCreatedAt(),
                brand.getUpdatedAt()
        );
    }
}

