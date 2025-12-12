package com.deliveryapp.backend.dto;

import com.deliveryapp.backend.enums.CourierStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCourierStatusRequest {
    @NotNull(message = "Статус курьера обязателен")
    private CourierStatus courierStatus;
}

