package com.user.service.service.impl;

import com.user.service.dto.HotelDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "HOTEL-SERVICE")
public interface IHotelServiceClient {

    @GetMapping("/api/hotels/{hotelId}")
    HotelDto getHotel(@PathVariable String hotelId);
}

