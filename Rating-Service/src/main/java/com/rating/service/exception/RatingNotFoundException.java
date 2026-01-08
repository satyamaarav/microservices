package com.rating.service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom exception for when a rating is not found
 */
@Getter
@Setter
@AllArgsConstructor
public class RatingNotFoundException extends RuntimeException {
    private String message;
    private String errorCode;

    public RatingNotFoundException(String message) {
        super(message);
        this.message = message;
        this.errorCode = "RATING_NOT_FOUND";
    }
}


