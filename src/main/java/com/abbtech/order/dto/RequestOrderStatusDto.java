package com.abbtech.order.dto;

import com.abbtech.order.model.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;

public record RequestOrderStatusDto(@NotNull OrderStatus status) {
}
