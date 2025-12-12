package com.deliveryapp.backend.exception;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(String message) {
        super(message);
    }
    
    public OrderNotFoundException(Integer id) {
        super("Заказ с ID " + id + " не найден");
    }
}

