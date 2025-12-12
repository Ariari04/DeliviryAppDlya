package com.deliveryapp.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TopUpBalanceRequest {
    @NotNull(message = "Сумма пополнения обязательна")
    @Positive(message = "Сумма должна быть положительной")
    private BigDecimal amount;
}

