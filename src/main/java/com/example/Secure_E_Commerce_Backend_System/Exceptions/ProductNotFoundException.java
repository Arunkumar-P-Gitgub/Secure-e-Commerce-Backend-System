package com.example.Secure_E_Commerce_Backend_System.Exceptions;

public class ProductNotFoundException extends RuntimeException  {
    public ProductNotFoundException(String message) {
        super(message);
    }
}
