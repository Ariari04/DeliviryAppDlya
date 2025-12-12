package com.deliveryapp.backend.exception;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {
        super(message);
    }
    
    public InsufficientBalanceException() {
        super("Недостаточно средств на балансе");
    }
}

