// exception/NotFoundException.java
package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class NotFoundException extends AppException {
    public NotFoundException(String resourceName, Object identifier) {
        super(
            String.format("%s олдсонгүй: %s", resourceName, identifier),
            HttpStatus.NOT_FOUND,
            "NOT_FOUND"
        );
    }
}