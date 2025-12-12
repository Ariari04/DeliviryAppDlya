package com.deliveryapp.backend.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
    
    public UserNotFoundException(Integer id) {
        super("Пользователь с ID " + id + " не найден");
    }
}

