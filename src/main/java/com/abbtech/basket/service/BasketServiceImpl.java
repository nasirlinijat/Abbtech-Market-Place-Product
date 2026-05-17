package com.abbtech.basket.service;

import com.abbtech.basket.dto.RequestBasketDto;
import com.abbtech.basket.dto.RequestBasketUpdateDto;
import com.abbtech.basket.dto.ResponseBasketDto;
import com.abbtech.basket.model.Basket;
import com.abbtech.basket.model.enums.BasketStatus;
import com.abbtech.basket.repository.BasketRepository;
import com.abbtech.common.exception.MarketPlaceErrorEnum;
import com.abbtech.common.exception.MarketPlaceException;
import com.abbtech.item.model.Item;
import com.abbtech.item.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BasketServiceImpl implements BasketService {

    private final BasketRepository basketRepository;
    private final ItemRepository itemRepository;

    @Override
    @Transactional
    public ResponseBasketDto add(RequestBasketDto request) {
        Item item = findItemByIdOrThrow(request.itemId());

        Basket basket = basketRepository
                .findByUserIdAndItemIdAndStatus(request.userId(), request.itemId(), BasketStatus.ACTIVE)
                .orElseGet(() -> {
                    Basket created = new Basket();
                    created.setUserId(request.userId());
                    created.setItem(item);
                    created.setCount(0);
                    created.setStatus(BasketStatus.ACTIVE);
                    return created;
                });

        basket.setCount(basket.getCount() + request.count());

        return mapToResponse(basketRepository.save(basket));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseBasketDto> getByUserId(Long userId) {
        return basketRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseBasketDto> getActiveByUserId(Long userId) {
        return basketRepository.findByUserIdAndStatus(userId, BasketStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public ResponseBasketDto update(Long id, RequestBasketUpdateDto request) {
        Basket basket = findBasketByIdOrThrow(id);

        if (request.count() != null) {
            basket.setCount(request.count());
        }

        if (request.status() != null) {
            basket.setStatus(request.status());
        }

        return mapToResponse(basketRepository.save(basket));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Basket basket = findBasketByIdOrThrow(id);
        basket.setStatus(BasketStatus.REMOVED);
        basketRepository.save(basket);
    }

    private ResponseBasketDto mapToResponse(Basket basket) {
        Item item = basket.getItem();
        return new ResponseBasketDto(
                basket.getId(),
                basket.getUserId(),
                item != null ? item.getId() : null,
                item != null ? item.getName() : null,
                item != null ? item.getPrice() : null,
                basket.getCount(),
                basket.getStatus(),
                basket.getCreatedAt(),
                basket.getUpdatedAt()
        );
    }

    private Basket findBasketByIdOrThrow(Long id) {
        return basketRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.BASKET_NOT_FOUND));
    }

    private Item findItemByIdOrThrow(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.ITEM_NOT_FOUND));
    }
}
