package com.rating.service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom exception for invalid input or validation failures
 */
@Getter
@Setter
@AllArgsConstructor
public class InvalidInputException extends RuntimeException {
    private String message;
    private String errorCode;

    public InvalidInputException(String message) {
        super(message);
        this.message = message;
        this.errorCode = "INVALID_INPUT";
    }
}

