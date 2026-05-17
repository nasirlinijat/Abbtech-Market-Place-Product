package com.abbtech.basket.repository;

import com.abbtech.basket.model.Basket;
import com.abbtech.basket.model.enums.BasketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BasketRepository extends JpaRepository<Basket, Long> {

    List<Basket> findByUserId(Long userId);

    List<Basket> findByUserIdAndStatus(Long userId, BasketStatus status);

    Optional<Basket> findByUserIdAndItemIdAndStatus(Long userId, Long itemId, BasketStatus status);
}
