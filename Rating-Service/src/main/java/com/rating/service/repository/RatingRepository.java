package com.rating.service.repository;

import com.rating.service.model.Rating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for Rating entity
 * Provides CRUD operations and custom queries
 */
@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    /**
     * Find all ratings for a specific service
     */
    List<Rating> findByServiceId(String serviceId);

    /**
     * Find all ratings by service type
     */
    List<Rating> findByServiceType(String serviceType);

    /**
     * Find all ratings by user
     */
    List<Rating> findByUserId(String userId);

    /**
     * Find ratings by status
     */
    List<Rating> findByStatus(String status);

    /**
     * Find ratings within a rating range
     */
    List<Rating> findByRatingValueBetween(Double minRating, Double maxRating);

    /**
     * Find ratings for a service within a rating range
     */
    @Query("SELECT r FROM Rating r WHERE r.serviceId = :serviceId AND r.ratingValue BETWEEN :minRating AND :maxRating")
    List<Rating> findRatingsByServiceAndRange(@Param("serviceId") String serviceId,
                                             @Param("minRating") Double minRating,
                                             @Param("maxRating") Double maxRating);

    /**
     * Get average rating for a service
     */
    @Query("SELECT AVG(r.ratingValue) FROM Rating r WHERE r.serviceId = :serviceId")
    Double getAverageRatingForService(@Param("serviceId") String serviceId);

    /**
     * Count ratings for a service
     */
    Long countByServiceId(String serviceId);

    /**
     * Count ratings by user
     */
    Long countByUserId(String userId);

    /**
     * Check if user already rated a service
     */
    boolean existsByServiceIdAndUserId(String serviceId, String userId);
}

