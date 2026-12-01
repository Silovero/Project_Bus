package com.example.bus;

public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}