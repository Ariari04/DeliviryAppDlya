package com.deliveryapp.backend.dto;

import com.deliveryapp.backend.enums.OrderStatus;
import com.deliveryapp.backend.enums.PaymentMethod;
import com.deliveryapp.backend.enums.TransportType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;

@Getter
@Setter
public class OrderResponseDto {
    private Integer id;
    private Integer userId;
    private Integer courierId;
    private TransportType transportType;
    private Double pointALatitude;
    private Double pointALongitude;
    private Double pointBLatitude;
    private Double pointBLongitude;
    private OrderStatus orderStatus;
    private Instant createdAt;
    private LocalTime duration;
    private PaymentMethod paymentMethod;
    private BigDecimal paymentAmount;
    private String courierComment;
}

