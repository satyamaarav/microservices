package com.rating.service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom exception for duplicate resource conflicts
 */
@Getter
@Setter
@AllArgsConstructor
public class DuplicateResourceException extends RuntimeException {
    private String message;
    private String errorCode;

    public DuplicateResourceException(String message) {
        super(message);
        this.message = message;
        this.errorCode = "DUPLICATE_RESOURCE";
    }
}

