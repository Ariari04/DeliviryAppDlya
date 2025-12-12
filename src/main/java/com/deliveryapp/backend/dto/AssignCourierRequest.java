package com.deliveryapp.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssignCourierRequest {
    @NotNull(message = "ID курьера обязателен")
    private Integer courierId;
}

