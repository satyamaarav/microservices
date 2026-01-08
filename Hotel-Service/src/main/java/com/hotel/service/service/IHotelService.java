package com.hotel.service.service;

import com.hotel.service.model.Hotel;
import java.util.List;

/**
 * Interface for Hotel Service operations
 * Defines all business logic methods for hotel management
 */
public interface IHotelService {

    // CREATE
    Hotel createHotel(Hotel hotel);

    // READ
    Hotel getHotelById(String id);
    Hotel getHotelByName(String name);
    List<Hotel> getAllHotels();
    List<Hotel> getHotelsByCity(String city);
    List<Hotel> getHotelsByCountry(String country);
    List<Hotel> getHotelsByCityAndCountry(String city, String country);
    List<Hotel> getHotelsByStatus(String status);
    List<Hotel> getHotelsByRating(Double minRating);
    List<Hotel> getHotelsByPriceRange(Double minPrice, Double maxPrice);
    List<Hotel> getHotelsWithAvailableRooms(Integer rooms);
    long getTotalHotelCount();

    // UPDATE
    Hotel updateHotel(String id, Hotel hotel);
    Hotel updateHotelPrice(String id, Double price);
    Hotel updateHotelStatus(String id, String status);
    Hotel updateHotelRating(String id, Double rating);
    Hotel updateAvailableRooms(String id, Integer rooms);

    // DELETE
    boolean deleteHotelById(String id);
    boolean deleteHotelByName(String name);
    void deleteAllHotels();

    // VALIDATION
    boolean validateHotelName(String name);
    boolean validateEmail(String email);
    boolean validatePhoneNumber(String phone);
    boolean validatePrice(Double price);
    boolean validateRating(Double rating);

    // EXISTENCE CHECK
    boolean hotelExistsById(String id);
    boolean hotelExistsByName(String name);
    boolean hotelExistsByEmail(String email);
}

