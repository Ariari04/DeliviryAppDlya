package com.deliveryapp.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateCourierLocationRequest {
    @NotNull(message = "Широта обязательна")
    private Double latitude;
    
    @NotNull(message = "Долгота обязательна")
    private Double longitude;
}

