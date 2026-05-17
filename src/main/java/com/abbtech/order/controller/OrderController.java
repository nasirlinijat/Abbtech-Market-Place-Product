package com.abbtech.order.controller;

import com.abbtech.order.dto.RequestOrderDto;
import com.abbtech.order.dto.RequestOrderStatusDto;
import com.abbtech.order.dto.ResponseOrderDto;
import com.abbtech.order.service.OrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
@Validated
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseOrderDto create(@Valid @RequestBody RequestOrderDto request) {
        return orderService.create(request);
    }

    @PostMapping("/from-basket")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseOrderDto createFromBasket(
            @RequestParam @Positive Long userId,
            @RequestParam(required = false) @Positive Long paymentId
    ) {
        return orderService.createFromBasket(userId, paymentId);
    }

    @GetMapping("/{id}")
    public ResponseOrderDto getById(@PathVariable @Positive Long id) {
        return orderService.getById(id);
    }

    @GetMapping("/users/{userId}")
    public List<ResponseOrderDto> getByUserId(@PathVariable @Positive Long userId) {
        return orderService.getByUserId(userId);
    }

    @PatchMapping("/{id}/status")
    public ResponseOrderDto updateStatus(
            @PathVariable @Positive Long id,
            @Valid @RequestBody RequestOrderStatusDto request
    ) {
        return orderService.updateStatus(id, request);
    }
}
