package com.rating.service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Rating entity for rating services (hotels, restaurants, etc.)
 * Stores ratings with comments and timestamps
 */
@Entity
@Table(name = "ratings")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Rating {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Service ID is required")
    private String serviceId;

    @NotNull(message = "Service type is required")
    @Size(min = 2, max = 50, message = "Service type must be between 2 and 50 characters")
    private String serviceType;  // HOTEL, RESTAURANT, etc.

    @NotNull(message = "Rating value is required")
    @DecimalMin(value = "1.0", message = "Rating must be at least 1.0")
    @DecimalMax(value = "5.0", message = "Rating must not exceed 5.0")
    private Double ratingValue;

    @NotNull(message = "User ID is required")
    private String userId;

    @NotNull(message = "User name is required")
    @Size(min = 2, max = 100, message = "User name must be between 2 and 100 characters")
    private String userName;

    @Size(max = 500, message = "Comment cannot exceed 500 characters")
    private String comment;

    @NotNull(message = "Status is required")
    private String status;  // ACTIVE, INACTIVE, FLAGGED

    private Integer helpfulCount;

    private Integer unhelpfulCount;

    private Long createdAt;

    private Long updatedAt;

    @Override
    public String toString() {
        return "Rating{" +
                "id=" + id +
                ", serviceId='" + serviceId + '\'' +
                ", serviceType='" + serviceType + '\'' +
                ", ratingValue=" + ratingValue +
                ", userId='" + userId + '\'' +
                ", userName='" + userName + '\'' +
                ", status='" + status + '\'' +
                ", helpfulCount=" + helpfulCount +
                ", unhelpfulCount=" + unhelpfulCount +
                '}';
    }
}

