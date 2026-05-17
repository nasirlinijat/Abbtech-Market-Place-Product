package com.abbtech.item.service;

import com.abbtech.item.dto.RequestItemDto;
import com.abbtech.item.dto.ResponseItemDto;
import com.abbtech.common.exception.MarketPlaceErrorEnum;
import com.abbtech.common.exception.MarketPlaceException;
import com.abbtech.brand.model.Brand;
import com.abbtech.category.model.Category;
import com.abbtech.item.model.Item;
import com.abbtech.common.enums.SortDirectionEnum;
import com.abbtech.brand.repository.BrandRepository;
import com.abbtech.category.repository.CategoryRepository;
import com.abbtech.item.repository.ItemRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService {

    private final ItemRepository itemRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;

    public ItemServiceImpl(ItemRepository itemRepository,
                           BrandRepository brandRepository,
                           CategoryRepository categoryRepository) {
        this.itemRepository = itemRepository;
        this.brandRepository = brandRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public ResponseItemDto add(RequestItemDto request) {
        Item item = mapToItem(request);
        Item savedItem = itemRepository.save(item);
        return mapToResponseItemDto(savedItem);
    }

    @Override
    @Transactional
    public void saveAll(List<RequestItemDto> request) {
        List<Item> items = request.stream()
                .map(this::mapToItem)
                .toList();

        itemRepository.saveAll(items);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ResponseItemDto> getAll(int pageNumber,
                                        int pageSize,
                                        String sortField,
                                        SortDirectionEnum sortDirectionEnum) {

        Sort sort = Sort.by(
                Sort.Direction.valueOf(sortDirectionEnum.name()),
                sortField
        );

        PageRequest pageRequest = PageRequest.of(pageNumber, pageSize, sort);

        Page<Item> pageItems = itemRepository.findAll(pageRequest);

        return pageItems.map(this::mapToResponseItemDto);
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseItemDto getById(Long id) {
        Item item = findItemByIdOrThrow(id);
        return mapToResponseItemDto(item);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Item item = findItemByIdOrThrow(id);
        itemRepository.delete(item);
    }

    @Override
    @Transactional
    public ResponseItemDto updateByName(String name, RequestItemDto requestItemDto) {
        Item item = findItemByNameOrThrow(name);

        Brand brand = findBrandByIdOrThrow(requestItemDto.brandId());
        Category category = findCategoryByIdOrThrow(requestItemDto.categoryId());

        item.setName(requestItemDto.name());
        item.setPrice(requestItemDto.price());
        item.setImage(requestItemDto.image());
        item.setDescription(requestItemDto.description());
        item.setBrand(brand);
        item.setCategory(category);

        Item updatedItem = itemRepository.save(item);
        return mapToResponseItemDto(updatedItem);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseItemDto> getPriceRange(double min, double max) {
        return itemRepository.findAll()
                .stream()
                .filter(item -> item.getPrice() != null
                        && item.getPrice().doubleValue() >= min
                        && item.getPrice().doubleValue() <= max)
                .map(this::mapToResponseItemDto)
                .toList();
    }

    @Override
    @Transactional
    public ResponseItemDto partialUpdateByName(String name, String itemDescription) {
        Item item = findItemByNameOrThrow(name);
        item.setDescription(itemDescription);

        Item updatedItem = itemRepository.save(item);
        return mapToResponseItemDto(updatedItem);
    }

    private Item mapToItem(RequestItemDto request) {
        Brand brand = findBrandByIdOrThrow(request.brandId());
        Category category = findCategoryByIdOrThrow(request.categoryId());

        Item item = new Item();
        item.setName(request.name());
        item.setPrice(request.price());
        item.setImage(request.image());
        item.setDescription(request.description());
        item.setBrand(brand);
        item.setCategory(category);

        if (item.getIsActive() == null) {
            item.setIsActive(true);
        }

        if (item.getIsDeleted() == null) {
            item.setIsDeleted(false);
        }

        return item;
    }

    private ResponseItemDto mapToResponseItemDto(Item item) {
        return new ResponseItemDto(
                item.getId(),
                item.getName(),
                item.getPrice(),
                item.getImage(),
                item.getDescription()
        );
    }

    private Item findItemByIdOrThrow(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.ITEM_NOT_FOUND));
    }

    private Item findItemByNameOrThrow(String name) {
        return itemRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.ITEM_NOT_FOUND));
    }

    private Brand findBrandByIdOrThrow(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.BRAND_NOT_FOUND));
    }

    private Category findCategoryByIdOrThrow(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.CATEGORY_NOT_FOUND));
    }
}
