package com.rating.service.service;

import com.rating.service.model.Rating;
import java.util.List;

/**
 * Interface for Rating Service operations
 * Defines all business logic methods for rating management
 */
public interface IRatingService {

    // CREATE
    Rating createRating(Rating rating);

    // READ
    Rating getRatingById(Long id);
    List<Rating> getAllRatings();
    List<Rating> getRatingsByServiceId(String serviceId);
    List<Rating> getRatingsByServiceType(String serviceType);
    List<Rating> getRatingsByUserId(String userId);
    List<Rating> getRatingsByStatus(String status);
    List<Rating> getRatingsByRatingRange(Double minRating, Double maxRating);
    List<Rating> getRatingsByServiceAndRange(String serviceId, Double minRating, Double maxRating);
    long getTotalRatingCount();
    long getRatingCountForService(String serviceId);
    long getRatingCountForUser(String userId);

    // AVERAGE & STATISTICS
    Double getAverageRatingForService(String serviceId);

    // UPDATE
    Rating updateRating(Long id, Rating rating);
    Rating updateRatingValue(Long id, Double ratingValue);
    Rating updateRatingComment(Long id, String comment);
    Rating updateRatingStatus(Long id, String status);
    Rating updateHelpfulCount(Long id, Integer count);

    // DELETE
    boolean deleteRatingById(Long id);
    void deleteAllRatingsForService(String serviceId);
    void deleteAllRatings();

    // VALIDATION
    boolean validateRatingValue(Double value);
    boolean validateServiceType(String serviceType);
    boolean validateComment(String comment);

    // EXISTENCE CHECK
    boolean ratingExists(Long id);
    boolean userAlreadyRatedService(String serviceId, String userId);
}

