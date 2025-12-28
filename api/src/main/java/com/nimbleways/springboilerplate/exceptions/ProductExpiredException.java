package com.nimbleways.springboilerplate.exceptions;

import java.time.LocalDate;

public class ProductExpiredException extends RuntimeException {
    public ProductExpiredException(String productName, LocalDate expiryDate) {
        super("Product '" + productName + "' expired on " + expiryDate);
    }
}
