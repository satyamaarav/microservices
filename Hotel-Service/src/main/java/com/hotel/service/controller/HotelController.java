package com.hotel.service.controller;

import com.hotel.service.model.Hotel;
import com.hotel.service.service.impl.HotelServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST Controller for Hotel Service API
 * Handles all HTTP requests related to hotel operations
 */
@RestController
@RequestMapping("/api/hotels")
@AllArgsConstructor
@Slf4j
public class HotelController {

    private final HotelServiceImpl hotelService;

    // ==================== CREATE ENDPOINTS ====================

    @PostMapping
    public ResponseEntity<Map<String, Object>> createHotel(@RequestBody Hotel hotel) {
        log.info("POST request to create hotel: {}", hotel.getName());
        Hotel createdHotel = hotelService.createHotel(hotel);
        return buildSuccessResponse("Hotel created successfully", createdHotel, HttpStatus.CREATED);
    }

    // ==================== READ ENDPOINTS ====================

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllHotels() {
        log.info("GET request to fetch all hotels");
        List<Hotel> hotels = hotelService.getAllHotels();
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getHotelById(@PathVariable String id) {
        log.info("GET request to fetch hotel by ID: {}", id);
        Hotel hotel = hotelService.getHotelById(id);
        return buildSuccessResponse("Hotel retrieved successfully", hotel, HttpStatus.OK);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Map<String, Object>> getHotelByName(@PathVariable String name) {
        log.info("GET request to fetch hotel by name: {}", name);
        Hotel hotel = hotelService.getHotelByName(name);
        return buildSuccessResponse("Hotel retrieved successfully", hotel, HttpStatus.OK);
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<Map<String, Object>> getHotelsByCity(@PathVariable String city) {
        log.info("GET request to fetch hotels by city: {}", city);
        List<Hotel> hotels = hotelService.getHotelsByCity(city);
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/country/{country}")
    public ResponseEntity<Map<String, Object>> getHotelsByCountry(@PathVariable String country) {
        log.info("GET request to fetch hotels by country: {}", country);
        List<Hotel> hotels = hotelService.getHotelsByCountry(country);
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/location/city/{city}/country/{country}")
    public ResponseEntity<Map<String, Object>> getHotelsByCityAndCountry(
            @PathVariable String city,
            @PathVariable String country) {
        log.info("GET request to fetch hotels by city: {} and country: {}", city, country);
        List<Hotel> hotels = hotelService.getHotelsByCityAndCountry(city, country);
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Map<String, Object>> getHotelsByStatus(@PathVariable String status) {
        log.info("GET request to fetch hotels by status: {}", status);
        List<Hotel> hotels = hotelService.getHotelsByStatus(status);
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/rating/{rating}")
    public ResponseEntity<Map<String, Object>> getHotelsByRating(@PathVariable Double rating) {
        log.info("GET request to fetch hotels with rating >= {}", rating);
        List<Hotel> hotels = hotelService.getHotelsByRating(rating);
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/price")
    public ResponseEntity<Map<String, Object>> getHotelsByPriceRange(
            @RequestParam Double minPrice,
            @RequestParam Double maxPrice) {
        log.info("GET request to fetch hotels between {} and {}", minPrice, maxPrice);
        List<Hotel> hotels = hotelService.getHotelsByPriceRange(minPrice, maxPrice);
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/rooms/{available}")
    public ResponseEntity<Map<String, Object>> getHotelsWithAvailableRooms(@PathVariable Integer available) {
        log.info("GET request to fetch hotels with available rooms > {}", available);
        List<Hotel> hotels = hotelService.getHotelsWithAvailableRooms(available);
        return buildSuccessResponse("Hotels retrieved successfully", hotels, HttpStatus.OK);
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getTotalHotelCount() {
        log.info("GET request to get total hotel count");
        long count = hotelService.getTotalHotelCount();
        return buildSuccessResponse("Total hotel count retrieved", Map.of("count", count), HttpStatus.OK);
    }

    // ==================== UPDATE ENDPOINTS ====================

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateHotel(
            @PathVariable String id,
            @RequestBody Hotel hotel) {
        log.info("PUT request to update hotel with ID: {}", id);
        Hotel updatedHotel = hotelService.updateHotel(id, hotel);
        return buildSuccessResponse("Hotel updated successfully", updatedHotel, HttpStatus.OK);
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<Map<String, Object>> updateHotelPrice(
            @PathVariable String id,
            @RequestParam Double price) {
        log.info("PATCH request to update price for hotel ID: {}", id);
        Hotel updatedHotel = hotelService.updateHotelPrice(id, price);
        return buildSuccessResponse("Hotel price updated successfully", updatedHotel, HttpStatus.OK);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> updateHotelStatus(
            @PathVariable String id,
            @RequestParam String status) {
        log.info("PATCH request to update status for hotel ID: {}", id);
        Hotel updatedHotel = hotelService.updateHotelStatus(id, status);
        return buildSuccessResponse("Hotel status updated successfully", updatedHotel, HttpStatus.OK);
    }

    @PatchMapping("/{id}/rating")
    public ResponseEntity<Map<String, Object>> updateHotelRating(
            @PathVariable String id,
            @RequestParam Double rating) {
        log.info("PATCH request to update rating for hotel ID: {}", id);
        Hotel updatedHotel = hotelService.updateHotelRating(id, rating);
        return buildSuccessResponse("Hotel rating updated successfully", updatedHotel, HttpStatus.OK);
    }

    @PatchMapping("/{id}/rooms")
    public ResponseEntity<Map<String, Object>> updateAvailableRooms(
            @PathVariable String id,
            @RequestParam Integer rooms) {
        log.info("PATCH request to update available rooms for hotel ID: {}", id);
        Hotel updatedHotel = hotelService.updateAvailableRooms(id, rooms);
        return buildSuccessResponse("Available rooms updated successfully", updatedHotel, HttpStatus.OK);
    }

    // ==================== DELETE ENDPOINTS ====================

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteHotelById(@PathVariable String id) {
        log.info("DELETE request to delete hotel with ID: {}", id);
        hotelService.deleteHotelById(id);
        return buildSuccessResponse("Hotel deleted successfully", null, HttpStatus.OK);
    }

    @DeleteMapping("/name/{name}")
    public ResponseEntity<Map<String, Object>> deleteHotelByName(@PathVariable String name) {
        log.info("DELETE request to delete hotel with name: {}", name);
        hotelService.deleteHotelByName(name);
        return buildSuccessResponse("Hotel deleted successfully", null, HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<Map<String, Object>> deleteAllHotels() {
        log.info("DELETE request to delete all hotels");
        hotelService.deleteAllHotels();
        return buildSuccessResponse("All hotels deleted successfully", null, HttpStatus.OK);
    }

    // ==================== VALIDATION ENDPOINTS ====================

    @PostMapping("/validate/name")
    public ResponseEntity<Map<String, Object>> validateHotelName(@RequestParam String name) {
        log.info("POST request to validate hotel name: {}", name);
        boolean isValid = hotelService.validateHotelName(name);
        return buildSuccessResponse("Name validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/email")
    public ResponseEntity<Map<String, Object>> validateEmail(@RequestParam String email) {
        log.info("POST request to validate email: {}", email);
        boolean isValid = hotelService.validateEmail(email);
        return buildSuccessResponse("Email validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/phone")
    public ResponseEntity<Map<String, Object>> validatePhoneNumber(@RequestParam String phone) {
        log.info("POST request to validate phone: {}", phone);
        boolean isValid = hotelService.validatePhoneNumber(phone);
        return buildSuccessResponse("Phone validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/price")
    public ResponseEntity<Map<String, Object>> validatePrice(@RequestParam Double price) {
        log.info("POST request to validate price: {}", price);
        boolean isValid = hotelService.validatePrice(price);
        return buildSuccessResponse("Price validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/rating")
    public ResponseEntity<Map<String, Object>> validateRating(@RequestParam Double rating) {
        log.info("POST request to validate rating: {}", rating);
        boolean isValid = hotelService.validateRating(rating);
        return buildSuccessResponse("Rating validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    // ==================== EXISTENCE CHECK ENDPOINTS ====================

    @GetMapping("/exists/id/{id}")
    public ResponseEntity<Map<String, Object>> hotelExistsById(@PathVariable String id) {
        log.info("GET request to check if hotel exists with ID: {}", id);
        boolean exists = hotelService.hotelExistsById(id);
        return buildSuccessResponse("Hotel existence check completed", Map.of("exists", exists), HttpStatus.OK);
    }

    @GetMapping("/exists/name/{name}")
    public ResponseEntity<Map<String, Object>> hotelExistsByName(@PathVariable String name) {
        log.info("GET request to check if hotel exists with name: {}", name);
        boolean exists = hotelService.hotelExistsByName(name);
        return buildSuccessResponse("Hotel existence check completed", Map.of("exists", exists), HttpStatus.OK);
    }

    @GetMapping("/exists/email/{email}")
    public ResponseEntity<Map<String, Object>> hotelExistsByEmail(@PathVariable String email) {
        log.info("GET request to check if hotel exists with email: {}", email);
        boolean exists = hotelService.hotelExistsByEmail(email);
        return buildSuccessResponse("Hotel existence check completed", Map.of("exists", exists), HttpStatus.OK);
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

