package com.hotel.service.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * Custom exception for when a hotel is not found
 */
@Getter
@Setter
@AllArgsConstructor
public class HotelNotFoundException extends RuntimeException {
    private String message;
    private String errorCode;

    public HotelNotFoundException(String message) {
        super(message);
        this.message = message;
        this.errorCode = "HOTEL_NOT_FOUND";
    }
}


