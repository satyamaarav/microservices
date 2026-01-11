package com.rating.service.service.impl;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "RATING-SERVICE")
public interface IRatingServiceClient {

    @GetMapping("/api/ratings/users/{userId}")
    List<RatingDto> getRatingsByUser(@PathVariable String userId);
}

