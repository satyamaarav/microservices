package com.hotel.service.repository;

import com.hotel.service.model.Hotel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * MongoDB repository for Hotel entity
 * Provides CRUD operations and custom queries
 */
@Repository
public interface HotelRepository extends MongoRepository<Hotel, String> {

    /**
     * Find hotel by name
     */
    Hotel findByName(String name);

    /**
     * Find hotels by city
     */
    List<Hotel> findByCity(String city);

    /**
     * Find hotels by country
     */
    List<Hotel> findByCountry(String country);

    /**
     * Find hotels by city and country
     */
    List<Hotel> findByCityAndCountry(String city, String country);

    /**
     * Find hotels by status
     */
    List<Hotel> findByStatus(String status);

    /**
     * Find hotels by rating (greater than or equal to)
     */
    List<Hotel> findByRatingGreaterThanEqual(Double rating);

    /**
     * Find hotels by price range
     */
    List<Hotel> findByPricePerNightBetween(Double minPrice, Double maxPrice);

    /**
     * Find hotels with available rooms
     */
    List<Hotel> findByAvailableRoomsGreaterThan(Integer rooms);

    /**
     * Check if hotel exists by name
     */
    boolean existsByName(String name);

    /**
     * Check if hotel exists by email
     */
    boolean existsByEmail(String email);
}

