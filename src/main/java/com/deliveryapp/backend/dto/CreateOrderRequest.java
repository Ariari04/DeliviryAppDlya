package com.deliveryapp.backend.dto;

import com.deliveryapp.backend.enums.PaymentMethod;
import com.deliveryapp.backend.enums.TransportType;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CreateOrderRequest {
    @NotNull(message = "Точка отправления (широта) обязательна")
    private Double pointALatitude;
    
    @NotNull(message = "Точка отправления (долгота) обязательна")
    private Double pointALongitude;
    
    @NotNull(message = "Точка назначения (широта) обязательна")
    private Double pointBLatitude;
    
    @NotNull(message = "Точка назначения (долгота) обязательна")
    private Double pointBLongitude;
    
    @NotNull(message = "Тип транспорта обязателен")
    private TransportType transportType;
    
    @NotNull(message = "Способ оплаты обязателен")
    private PaymentMethod paymentMethod;
    
    @NotNull(message = "Сумма оплаты обязательна")
    private BigDecimal paymentAmount;
}

