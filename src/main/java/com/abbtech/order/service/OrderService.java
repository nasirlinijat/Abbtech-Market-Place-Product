package com.abbtech.order.service;

import com.abbtech.order.dto.RequestOrderDto;
import com.abbtech.order.dto.RequestOrderStatusDto;
import com.abbtech.order.dto.ResponseOrderDto;

import java.util.List;

public interface OrderService {

    ResponseOrderDto create(RequestOrderDto request);

    ResponseOrderDto createFromBasket(Long userId, Long paymentId);

    ResponseOrderDto getById(Long id);

    List<ResponseOrderDto> getByUserId(Long userId);

    ResponseOrderDto updateStatus(Long id, RequestOrderStatusDto request);
}
