package com.deliveryapp.backend.exception;

public class OrderAlreadyAssignedException extends RuntimeException {
    public OrderAlreadyAssignedException(String message) {
        super(message);
    }
    
    public OrderAlreadyAssignedException() {
        super("Заказ уже назначен на курьера");
    }
}

