package com.abbtech.basket.controller;

import com.abbtech.basket.dto.RequestBasketDto;
import com.abbtech.basket.dto.RequestBasketUpdateDto;
import com.abbtech.basket.dto.ResponseBasketDto;
import com.abbtech.basket.service.BasketService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/basket")
@RequiredArgsConstructor
@Validated
public class BasketController {

    private final BasketService basketService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseBasketDto add(@Valid @RequestBody RequestBasketDto request) {
        return basketService.add(request);
    }

    @GetMapping("/users/{userId}")
    public List<ResponseBasketDto> getByUserId(@PathVariable @Positive Long userId) {
        return basketService.getByUserId(userId);
    }

    @GetMapping("/users/{userId}/active")
    public List<ResponseBasketDto> getActiveByUserId(@PathVariable @Positive Long userId) {
        return basketService.getActiveByUserId(userId);
    }

    @PatchMapping("/{id}")
    public ResponseBasketDto update(@PathVariable @Positive Long id, @Valid @RequestBody RequestBasketUpdateDto request) {
        return basketService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable @Positive Long id) {
        basketService.delete(id);
    }
}
