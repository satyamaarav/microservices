package com.user.service.service.impl;

import com.user.service.dto.RatingDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RATING-SERVICE")
public interface IRatingServiceClient {

    @GetMapping("/api/ratings/users/{userId}")
    List<RatingDto> getRatingsByUser(@PathVariable String userId);
}
