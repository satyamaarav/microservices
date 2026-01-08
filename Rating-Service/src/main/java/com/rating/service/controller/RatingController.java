package com.rating.service.controller;

import com.rating.service.model.Rating;
import com.rating.service.service.impl.RatingServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Rating Service API
 * Handles all HTTP requests related to rating operations
 */
@RestController
@RequestMapping("/api/ratings")
@AllArgsConstructor
@Slf4j
public class RatingController {

    private final RatingServiceImpl ratingService;

    // ==================== CREATE ENDPOINTS ====================

    @PostMapping
    public ResponseEntity<Map<String, Object>> createRating(@RequestBody Rating rating) {
        log.info("POST request to create rating for service: {}", rating.getServiceId());
        Rating createdRating = ratingService.createRating(rating);
        return buildSuccessResponse("Rating created successfully", createdRating, HttpStatus.CREATED);
    }

    // ==================== READ ENDPOINTS ====================

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllRatings() {
        log.info("GET request to fetch all ratings");
        List<Rating> ratings = ratingService.getAllRatings();
        return buildSuccessResponse("Ratings retrieved successfully", ratings, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getRatingById(@PathVariable Long id) {
        log.info("GET request to fetch rating by ID: {}", id);
        Rating rating = ratingService.getRatingById(id);
        return buildSuccessResponse("Rating retrieved successfully", rating, HttpStatus.OK);
    }

    @GetMapping("/service/{serviceId}")
    public ResponseEntity<Map<String, Object>> getRatingsByServiceId(@PathVariable String serviceId) {
        log.info("GET request to fetch ratings for service: {}", serviceId);
        List<Rating> ratings = ratingService.getRatingsByServiceId(serviceId);
        return buildSuccessResponse("Ratings retrieved successfully", ratings, HttpStatus.OK);
    }

    @GetMapping("/type/{serviceType}")
    public ResponseEntity<Map<String, Object>> getRatingsByServiceType(@PathVariable String serviceType) {
        log.info("GET request to fetch ratings by type: {}", serviceType);
        List<Rating> ratings = ratingService.getRatingsByServiceType(serviceType);
        return buildSuccessResponse("Ratings retrieved successfully", ratings, HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Map<String, Object>> getRatingsByUserId(@PathVariable String userId) {
        log.info("GET request to fetch ratings for user: {}", userId);
        List<Rating> ratings = ratingService.getRatingsByUserId(userId);
        return buildSuccessResponse("Ratings retrieved successfully", ratings, HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getRatingsByStatus(@PathVariable String status) {
        log.info("GET request to fetch ratings by status: {}", status);
        List<Rating> ratings = ratingService.getRatingsByStatus(status);
        return buildSuccessResponse("Ratings retrieved successfully", ratings, HttpStatus.OK);
    }

    @GetMapping("/range")
    public ResponseEntity<Map<String, Object>> getRatingsByRatingRange(
            @RequestParam Double minRating,
            @RequestParam Double maxRating) {
        log.info("GET request to fetch ratings between {} and {}", minRating, maxRating);
        List<Rating> ratings = ratingService.getRatingsByRatingRange(minRating, maxRating);
        return buildSuccessResponse("Ratings retrieved successfully", ratings, HttpStatus.OK);
    }

    @GetMapping("/service/{serviceId}/range")
    public ResponseEntity<Map<String, Object>> getRatingsByServiceAndRange(
            @PathVariable String serviceId,
            @RequestParam Double minRating,
            @RequestParam Double maxRating) {
        log.info("GET request to fetch ratings for service {} between {} and {}", serviceId, minRating, maxRating);
        List<Rating> ratings = ratingService.getRatingsByServiceAndRange(serviceId, minRating, maxRating);
        return buildSuccessResponse("Ratings retrieved successfully", ratings, HttpStatus.OK);
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getTotalRatingCount() {
        log.info("GET request to get total rating count");
        long count = ratingService.getTotalRatingCount();
        return buildSuccessResponse("Total rating count retrieved", Map.of("count", count), HttpStatus.OK);
    }

    @GetMapping("/service/{serviceId}/count")
    public ResponseEntity<Map<String, Object>> getRatingCountForService(@PathVariable String serviceId) {
        log.info("GET request to get rating count for service: {}", serviceId);
        long count = ratingService.getRatingCountForService(serviceId);
        return buildSuccessResponse("Rating count retrieved", Map.of("count", count), HttpStatus.OK);
    }

    @GetMapping("/user/{userId}/count")
    public ResponseEntity<Map<String, Object>> getRatingCountForUser(@PathVariable String userId) {
        log.info("GET request to get rating count for user: {}", userId);
        long count = ratingService.getRatingCountForUser(userId);
        return buildSuccessResponse("Rating count retrieved", Map.of("count", count), HttpStatus.OK);
    }

    @GetMapping("/service/{serviceId}/average")
    public ResponseEntity<Map<String, Object>> getAverageRatingForService(@PathVariable String serviceId) {
        log.info("GET request to get average rating for service: {}", serviceId);
        Double average = ratingService.getAverageRatingForService(serviceId);
        return buildSuccessResponse("Average rating retrieved", Map.of("averageRating", average), HttpStatus.OK);
    }

    // ==================== UPDATE ENDPOINTS ====================

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateRating(
            @PathVariable Long id,
            @RequestBody Rating rating) {
        log.info("PUT request to update rating with ID: {}", id);
        Rating updatedRating = ratingService.updateRating(id, rating);
        return buildSuccessResponse("Rating updated successfully", updatedRating, HttpStatus.OK);
    }

    @PatchMapping("/{id}/value")
    public ResponseEntity<Map<String, Object>> updateRatingValue(
            @PathVariable Long id,
            @RequestParam Double ratingValue) {
        log.info("PATCH request to update rating value for ID: {}", id);
        Rating updatedRating = ratingService.updateRatingValue(id, ratingValue);
        return buildSuccessResponse("Rating value updated successfully", updatedRating, HttpStatus.OK);
    }

    @PatchMapping("/{id}/comment")
    public ResponseEntity<Map<String, Object>> updateRatingComment(
            @PathVariable Long id,
            @RequestParam String comment) {
        log.info("PATCH request to update comment for rating ID: {}", id);
        Rating updatedRating = ratingService.updateRatingComment(id, comment);
        return buildSuccessResponse("Rating comment updated successfully", updatedRating, HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateRatingStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        log.info("PATCH request to update status for rating ID: {}", id);
        Rating updatedRating = ratingService.updateRatingStatus(id, status);
        return buildSuccessResponse("Rating status updated successfully", updatedRating, HttpStatus.OK);
    }

    @PatchMapping("/{id}/helpful")
    public ResponseEntity<Map<String, Object>> updateHelpfulCount(
            @PathVariable Long id,
            @RequestParam Integer count) {
        log.info("PATCH request to update helpful count for rating ID: {}", id);
        Rating updatedRating = ratingService.updateHelpfulCount(id, count);
        return buildSuccessResponse("Helpful count updated successfully", updatedRating, HttpStatus.OK);
    }

    // ==================== DELETE ENDPOINTS ====================

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteRatingById(@PathVariable Long id) {
        log.info("DELETE request to delete rating with ID: {}", id);
        ratingService.deleteRatingById(id);
        return buildSuccessResponse("Rating deleted successfully", null, HttpStatus.OK);
    }

    @DeleteMapping("/service/{serviceId}")
    public ResponseEntity<Map<String, Object>> deleteAllRatingsForService(@PathVariable String serviceId) {
        log.info("DELETE request to delete all ratings for service: {}", serviceId);
        ratingService.deleteAllRatingsForService(serviceId);
        return buildSuccessResponse("All ratings for service deleted successfully", null, HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<Map<String, Object>> deleteAllRatings() {
        log.info("DELETE request to delete all ratings");
        ratingService.deleteAllRatings();
        return buildSuccessResponse("All ratings deleted successfully", null, HttpStatus.OK);
    }

    // ==================== VALIDATION ENDPOINTS ====================

    @PostMapping("/validate/value")
    public ResponseEntity<Map<String, Object>> validateRatingValue(@RequestParam Double value) {
        log.info("POST request to validate rating value: {}", value);
        boolean isValid = ratingService.validateRatingValue(value);
        return buildSuccessResponse("Rating value validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/type")
    public ResponseEntity<Map<String, Object>> validateServiceType(@RequestParam String serviceType) {
        log.info("POST request to validate service type: {}", serviceType);
        boolean isValid = ratingService.validateServiceType(serviceType);
        return buildSuccessResponse("Service type validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/comment")
    public ResponseEntity<Map<String, Object>> validateComment(@RequestParam String comment) {
        log.info("POST request to validate comment");
        boolean isValid = ratingService.validateComment(comment);
        return buildSuccessResponse("Comment validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    // ==================== EXISTENCE CHECK ENDPOINTS ====================

    @GetMapping("/exists/{id}")
    public ResponseEntity<Map<String, Object>> ratingExists(@PathVariable Long id) {
        log.info("GET request to check if rating exists with ID: {}", id);
        boolean exists = ratingService.ratingExists(id);
        return buildSuccessResponse("Rating existence check completed", Map.of("exists", exists), HttpStatus.OK);
    }

    @GetMapping("/exists/service/{serviceId}/user/{userId}")
    public ResponseEntity<Map<String, Object>> userAlreadyRatedService(
            @PathVariable String serviceId,
            @PathVariable String userId) {
        log.info("GET request to check if user {} already rated service {}", userId, serviceId);
        boolean alreadyRated = ratingService.userAlreadyRatedService(serviceId, userId);
        return buildSuccessResponse("Rating check completed", Map.of("alreadyRated", alreadyRated), HttpStatus.OK);
    }

    // ==================== HELPER METHODS ====================

    private ResponseEntity<Map<String, Object>> buildSuccessResponse(String message, Object data, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", message);
        response.put("data", data);
        response.put("timestamp", System.currentTimeMillis());
        return new ResponseEntity<>(response, status);
    }
}

