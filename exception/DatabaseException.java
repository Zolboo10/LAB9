// exception/DatabaseException.java
package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class DatabaseException extends AppException {
    public DatabaseException(String message) {
        super(message, HttpStatus.INTERNAL_SERVER_ERROR, "DATABASE_ERROR");
    }

    public DatabaseException(String message, Throwable cause) {
        super(message, HttpStatus.INTERNAL_SERVER_ERROR, "DATABASE_ERROR");
        this.initCause(cause);
    }
}