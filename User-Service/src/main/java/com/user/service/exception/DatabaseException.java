package com.user.service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom exception for database operation errors
 */
@Getter
@Setter
@AllArgsConstructor
public class DatabaseException extends RuntimeException {
    private String message;
    private String errorCode;

    public DatabaseException(String message) {
        super(message);
        this.message = message;
        this.errorCode = "DATABASE_ERROR";
    }

    public DatabaseException(String message, Throwable cause) {
        super(message, cause);
        this.message = message;
        this.errorCode = "DATABASE_ERROR";
    }
}

