package com.user.service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom exception for when a user is not found
 */
@Getter
@Setter
@AllArgsConstructor
public class UserNotFoundException extends RuntimeException {
    private String message;
    private String errorCode;

    public UserNotFoundException(String message) {
        super(message);
        this.message = message;
        this.errorCode = "USER_NOT_FOUND";
    }
}
