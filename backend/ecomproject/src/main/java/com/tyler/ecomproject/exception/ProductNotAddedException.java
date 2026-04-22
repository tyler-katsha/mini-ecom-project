package com.tyler.ecomproject.exception;

public class ProductNotAddedException extends RuntimeException {
    public ProductNotAddedException(String message) {
        super(message);
    }
}
