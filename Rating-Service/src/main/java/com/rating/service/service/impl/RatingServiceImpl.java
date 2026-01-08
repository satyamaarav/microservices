package com.rating.service.service.impl;

import com.rating.service.model.Rating;
import com.rating.service.repository.RatingRepository;
import com.rating.service.service.IRatingService;
import com.rating.service.exception.RatingNotFoundException;
import com.rating.service.exception.InvalidInputException;
import com.rating.service.exception.DuplicateResourceException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Implementation of Rating Service
 * Contains all business logic for rating operations
 */
@Service
@Slf4j
@AllArgsConstructor
public class RatingServiceImpl implements IRatingService {

    private final RatingRepository ratingRepository;

    // ==================== CREATE ====================

    @Override
    public Rating createRating(Rating rating) {
        log.info("Creating new rating for service: {} by user: {}", rating.getServiceId(), rating.getUserId());

        if (userAlreadyRatedService(rating.getServiceId(), rating.getUserId())) {
            throw new DuplicateResourceException("User has already rated this service");
        }

        validateRatingValue(rating.getRatingValue());
        validateServiceType(rating.getServiceType());
        validateComment(rating.getComment());

        rating.setCreatedAt(System.currentTimeMillis());
        rating.setUpdatedAt(System.currentTimeMillis());
        rating.setHelpfulCount(0);
        rating.setUnhelpfulCount(0);

        Rating savedRating = ratingRepository.save(rating);
        log.info("Rating created successfully with ID: {}", savedRating.getId());

        return savedRating;
    }

    // ==================== READ ====================

    @Override
    public Rating getRatingById(Long id) {
        log.info("Fetching rating by ID: {}", id);
        return ratingRepository.findById(id)
                .orElseThrow(() -> new RatingNotFoundException("Rating not found with ID: " + id));
    }

    @Override
    public List<Rating> getAllRatings() {
        log.info("Fetching all ratings");
        List<Rating> ratings = ratingRepository.findAll();
        log.info("Found {} ratings", ratings.size());
        return ratings;
    }

    @Override
    public List<Rating> getRatingsByServiceId(String serviceId) {
        log.info("Fetching ratings for service: {}", serviceId);
        return ratingRepository.findByServiceId(serviceId);
    }

    @Override
    public List<Rating> getRatingsByServiceType(String serviceType) {
        log.info("Fetching ratings by service type: {}", serviceType);
        return ratingRepository.findByServiceType(serviceType);
    }

    @Override
    public List<Rating> getRatingsByUserId(String userId) {
        log.info("Fetching ratings for user: {}", userId);
        return ratingRepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingsByStatus(String status) {
        log.info("Fetching ratings by status: {}", status);
        return ratingRepository.findByStatus(status);
    }

    @Override
    public List<Rating> getRatingsByRatingRange(Double minRating, Double maxRating) {
        log.info("Fetching ratings between {} and {}", minRating, maxRating);
        validateRatingValue(minRating);
        validateRatingValue(maxRating);
        if (minRating > maxRating) {
            throw new InvalidInputException("Minimum rating cannot be greater than maximum rating");
        }
        return ratingRepository.findByRatingValueBetween(minRating, maxRating);
    }

    @Override
    public List<Rating> getRatingsByServiceAndRange(String serviceId, Double minRating, Double maxRating) {
        log.info("Fetching ratings for service {} between {} and {}", serviceId, minRating, maxRating);
        validateRatingValue(minRating);
        validateRatingValue(maxRating);
        return ratingRepository.findRatingsByServiceAndRange(serviceId, minRating, maxRating);
    }

    @Override
    public long getTotalRatingCount() {
        long count = ratingRepository.count();
        log.info("Total rating count: {}", count);
        return count;
    }

    @Override
    public long getRatingCountForService(String serviceId) {
        long count = ratingRepository.countByServiceId(serviceId);
        log.info("Rating count for service {}: {}", serviceId, count);
        return count;
    }

    @Override
    public long getRatingCountForUser(String userId) {
        long count = ratingRepository.countByUserId(userId);
        log.info("Rating count for user {}: {}", userId, count);
        return count;
    }

    @Override
    public Double getAverageRatingForService(String serviceId) {
        log.info("Fetching average rating for service: {}", serviceId);
        Double average = ratingRepository.getAverageRatingForService(serviceId);
        log.info("Average rating for service {}: {}", serviceId, average);
        return average != null ? Math.round(average * 100.0) / 100.0 : 0.0;
    }

    // ==================== UPDATE ====================

    @Override
    public Rating updateRating(Long id, Rating ratingDetails) {
        log.info("Updating rating with ID: {}", id);

        Rating rating = getRatingById(id);

        if (ratingDetails.getRatingValue() != null) {
            validateRatingValue(ratingDetails.getRatingValue());
            rating.setRatingValue(ratingDetails.getRatingValue());
        }

        if (ratingDetails.getComment() != null && !ratingDetails.getComment().isEmpty()) {
            validateComment(ratingDetails.getComment());
            rating.setComment(ratingDetails.getComment());
        }

        if (ratingDetails.getStatus() != null && !ratingDetails.getStatus().isEmpty()) {
            rating.setStatus(ratingDetails.getStatus());
        }

        rating.setUpdatedAt(System.currentTimeMillis());

        Rating updatedRating = ratingRepository.save(rating);
        log.info("Rating updated successfully with ID: {}", id);

        return updatedRating;
    }

    @Override
    public Rating updateRatingValue(Long id, Double ratingValue) {
        log.info("Updating rating value for ID: {}", id);
        Rating rating = getRatingById(id);
        validateRatingValue(ratingValue);
        rating.setRatingValue(ratingValue);
        rating.setUpdatedAt(System.currentTimeMillis());
        return ratingRepository.save(rating);
    }

    @Override
    public Rating updateRatingComment(Long id, String comment) {
        log.info("Updating comment for rating ID: {}", id);
        Rating rating = getRatingById(id);
        validateComment(comment);
        rating.setComment(comment);
        rating.setUpdatedAt(System.currentTimeMillis());
        return ratingRepository.save(rating);
    }

    @Override
    public Rating updateRatingStatus(Long id, String status) {
        log.info("Updating status for rating ID: {}", id);
        Rating rating = getRatingById(id);
        if (status == null || status.isEmpty()) {
            throw new InvalidInputException("Status cannot be null or empty");
        }
        rating.setStatus(status);
        rating.setUpdatedAt(System.currentTimeMillis());
        return ratingRepository.save(rating);
    }

    @Override
    public Rating updateHelpfulCount(Long id, Integer count) {
        log.info("Updating helpful count for rating ID: {}", id);
        Rating rating = getRatingById(id);
        if (count == null || count < 0) {
            throw new InvalidInputException("Helpful count must be non-negative");
        }
        rating.setHelpfulCount(count);
        rating.setUpdatedAt(System.currentTimeMillis());
        return ratingRepository.save(rating);
    }

    // ==================== DELETE ====================

    @Override
    public boolean deleteRatingById(Long id) {
        log.info("Deleting rating with ID: {}", id);

        if (!ratingExists(id)) {
            throw new RatingNotFoundException("Rating not found with ID: " + id);
        }

        ratingRepository.deleteById(id);
        log.info("Rating deleted successfully");
        return true;
    }

    @Override
    public void deleteAllRatingsForService(String serviceId) {
        log.info("Deleting all ratings for service: {}", serviceId);
        List<Rating> ratings = ratingRepository.findByServiceId(serviceId);
        ratingRepository.deleteAll(ratings);
        log.info("Deleted {} ratings for service", ratings.size());
    }

    @Override
    public void deleteAllRatings() {
        log.info("Deleting all ratings");
        ratingRepository.deleteAll();
        log.info("All ratings deleted successfully");
    }

    // ==================== VALIDATION ====================

    @Override
    public boolean validateRatingValue(Double value) {
        if (value == null) {
            throw new InvalidInputException("Rating value cannot be null");
        }
        if (value < 1.0 || value > 5.0) {
            throw new InvalidInputException("Rating value must be between 1.0 and 5.0");
        }
        return true;
    }

    @Override
    public boolean validateServiceType(String serviceType) {
        if (serviceType == null || serviceType.isEmpty()) {
            throw new InvalidInputException("Service type cannot be null or empty");
        }
        if (serviceType.length() < 2 || serviceType.length() > 50) {
            throw new InvalidInputException("Service type must be between 2 and 50 characters");
        }
        return true;
    }

    @Override
    public boolean validateComment(String comment) {
        if (comment != null && comment.length() > 500) {
            throw new InvalidInputException("Comment cannot exceed 500 characters");
        }
        return true;
    }

    // ==================== EXISTENCE CHECK ====================

    @Override
    public boolean ratingExists(Long id) {
        return ratingRepository.existsById(id);
    }

    @Override
    public boolean userAlreadyRatedService(String serviceId, String userId) {
        return ratingRepository.existsByServiceIdAndUserId(serviceId, userId);
    }
}

