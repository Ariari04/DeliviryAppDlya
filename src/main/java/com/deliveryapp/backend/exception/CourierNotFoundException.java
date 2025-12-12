package com.deliveryapp.backend.exception;

public class CourierNotFoundException extends RuntimeException {
    public CourierNotFoundException(String message) {
        super(message);
    }
    
    public CourierNotFoundException(Integer id) {
        super("Курьер с ID " + id + " не найден");
    }
}

