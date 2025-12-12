package com.deliveryapp.backend.dto;

import com.deliveryapp.backend.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateOrderStatusRequest {
    @NotNull(message = "Статус заказа обязателен")
    private OrderStatus orderStatus;
    
    private String courierComment; // Комментарий курьера при изменении статуса
}

