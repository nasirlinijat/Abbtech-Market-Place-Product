package com.abbtech.basket.service;

import com.abbtech.basket.dto.RequestBasketDto;
import com.abbtech.basket.dto.RequestBasketUpdateDto;
import com.abbtech.basket.dto.ResponseBasketDto;

import java.util.List;

public interface BasketService {

    ResponseBasketDto add(RequestBasketDto request);

    List<ResponseBasketDto> getByUserId(Long userId);

    List<ResponseBasketDto> getActiveByUserId(Long userId);

    ResponseBasketDto update(Long id, RequestBasketUpdateDto request);

    void delete(Long id);
}
