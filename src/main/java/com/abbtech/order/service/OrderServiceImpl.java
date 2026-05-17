package com.abbtech.order.service;

import com.abbtech.basket.model.Basket;
import com.abbtech.basket.model.enums.BasketStatus;
import com.abbtech.basket.repository.BasketRepository;
import com.abbtech.common.exception.MarketPlaceErrorEnum;
import com.abbtech.common.exception.MarketPlaceException;
import com.abbtech.item.model.Item;
import com.abbtech.item.repository.ItemRepository;
import com.abbtech.order.dto.*;
import com.abbtech.order.model.CustomerOrder;
import com.abbtech.order.model.OrderItem;
import com.abbtech.order.model.enums.OrderStatus;
import com.abbtech.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final BasketRepository basketRepository;
    private final ItemRepository itemRepository;

    @Override
    @Transactional
    public ResponseOrderDto create(RequestOrderDto request) {
        CustomerOrder order = new CustomerOrder();
        order.setUserId(request.userId());
        order.setPaymentId(request.paymentId());
        order.setStatus(OrderStatus.CREATED);

        List<OrderItem> orderItems = new ArrayList<>();
        for (RequestOrderItemDto itemRequest : request.items()) {
            orderItems.add(createOrderItem(order, itemRequest.itemId(), itemRequest.count()));
        }

        order.setOrderItems(orderItems);
        order.setTotalAmount(calculateTotal(orderItems));

        return mapToResponse(orderRepository.save(order));
    }

    @Override
    @Transactional
    public ResponseOrderDto createFromBasket(Long userId, Long paymentId) {
        List<Basket> baskets = basketRepository.findByUserIdAndStatus(userId, BasketStatus.ACTIVE);

        if (baskets.isEmpty()) {
            throw new MarketPlaceException(MarketPlaceErrorEnum.BASKET_EMPTY);
        }

        CustomerOrder order = new CustomerOrder();
        order.setUserId(userId);
        order.setPaymentId(paymentId);
        order.setStatus(OrderStatus.CREATED);

        List<OrderItem> orderItems = new ArrayList<>();
        for (Basket basket : baskets) {
            orderItems.add(createOrderItem(order, basket.getItem(), basket.getCount()));
            basket.setStatus(BasketStatus.ORDERED);
        }

        order.setOrderItems(orderItems);
        order.setTotalAmount(calculateTotal(orderItems));

        return mapToResponse(orderRepository.save(order));
    }

    @Override
    @Transactional(readOnly = true)
    public ResponseOrderDto getById(Long id) {
        return mapToResponse(findOrderByIdOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ResponseOrderDto> getByUserId(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public ResponseOrderDto updateStatus(Long id, RequestOrderStatusDto request) {
        CustomerOrder order = findOrderByIdOrThrow(id);
        order.setStatus(request.status());
        return mapToResponse(orderRepository.save(order));
    }

    private OrderItem createOrderItem(CustomerOrder order, Long itemId, Integer count) {
        return createOrderItem(order, findItemByIdOrThrow(itemId), count);
    }

    private OrderItem createOrderItem(CustomerOrder order, Item item, Integer count) {
        OrderItem orderItem = new OrderItem();
        orderItem.setOrder(order);
        orderItem.setItem(item);
        orderItem.setCount(count);
        orderItem.setPrice(item.getPrice());
        return orderItem;
    }

    private BigDecimal calculateTotal(List<OrderItem> orderItems) {
        return orderItems.stream()
                .map(orderItem -> orderItem.getPrice().multiply(BigDecimal.valueOf(orderItem.getCount())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private ResponseOrderDto mapToResponse(CustomerOrder order) {
        List<ResponseOrderItemDto> items = order.getOrderItems() == null
                ? List.of()
                : order.getOrderItems().stream().map(this::mapToResponse).toList();

        return new ResponseOrderDto(
                order.getId(),
                order.getUserId(),
                order.getPaymentId(),
                order.getStatus(),
                order.getTotalAmount(),
                order.getCreatedAt(),
                order.getUpdatedAt(),
                items
        );
    }

    private ResponseOrderItemDto mapToResponse(OrderItem orderItem) {
        Item item = orderItem.getItem();
        return new ResponseOrderItemDto(
                orderItem.getId(),
                item != null ? item.getId() : null,
                item != null ? item.getName() : null,
                orderItem.getCount(),
                orderItem.getPrice()
        );
    }

    private CustomerOrder findOrderByIdOrThrow(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.ORDER_NOT_FOUND));
    }

    private Item findItemByIdOrThrow(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new MarketPlaceException(MarketPlaceErrorEnum.ITEM_NOT_FOUND));
    }
}
