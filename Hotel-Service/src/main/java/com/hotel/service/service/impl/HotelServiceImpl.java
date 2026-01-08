package com.hotel.service.service.impl;

import com.hotel.service.model.Hotel;
import com.hotel.service.repository.HotelRepository;
import com.hotel.service.service.IHotelService;
import com.hotel.service.exception.HotelNotFoundException;
import com.hotel.service.exception.InvalidInputException;
import com.hotel.service.exception.DuplicateResourceException;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Implementation of Hotel Service
 * Contains all business logic for hotel operations
 */
@Service
@Slf4j
@AllArgsConstructor
public class HotelServiceImpl implements IHotelService {

    private final HotelRepository hotelRepository;

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    private static final String PHONE_REGEX = "^[0-9]{10}$";
    private static final Pattern PHONE_PATTERN = Pattern.compile(PHONE_REGEX);

    // ==================== CREATE ====================

    @Override
    public Hotel createHotel(Hotel hotel) {
        log.info("Creating new hotel: {}", hotel.getName());

        if (hotelExistsByName(hotel.getName())) {
            throw new DuplicateResourceException("Hotel with name " + hotel.getName() + " already exists");
        }

        if (hotelExistsByEmail(hotel.getEmail())) {
            throw new DuplicateResourceException("Hotel with email " + hotel.getEmail() + " already exists");
        }

        validateHotelName(hotel.getName());
        validateEmail(hotel.getEmail());
        validatePhoneNumber(hotel.getPhoneNumber());
        validatePrice(hotel.getPricePerNight());
        validateRating(hotel.getRating());

        hotel.setCreatedAt(System.currentTimeMillis());
        hotel.setUpdatedAt(System.currentTimeMillis());

        Hotel savedHotel = hotelRepository.save(hotel);
        log.info("Hotel created successfully with ID: {}", savedHotel.getId());

        return savedHotel;
    }

    // ==================== READ ====================

    @Override
    public Hotel getHotelById(String id) {
        log.info("Fetching hotel by ID: {}", id);
        return hotelRepository.findById(id)
                .orElseThrow(() -> new HotelNotFoundException("Hotel not found with ID: " + id));
    }

    @Override
    public Hotel getHotelByName(String name) {
        log.info("Fetching hotel by name: {}", name);
        Hotel hotel = hotelRepository.findByName(name);
        if (hotel == null) {
            throw new HotelNotFoundException("Hotel not found with name: " + name);
        }
        return hotel;
    }

    @Override
    public List<Hotel> getAllHotels() {
        log.info("Fetching all hotels");
        List<Hotel> hotels = hotelRepository.findAll();
        log.info("Found {} hotels", hotels.size());
        return hotels;
    }

    @Override
    public List<Hotel> getHotelsByCity(String city) {
        log.info("Fetching hotels by city: {}", city);
        return hotelRepository.findByCity(city);
    }

    @Override
    public List<Hotel> getHotelsByCountry(String country) {
        log.info("Fetching hotels by country: {}", country);
        return hotelRepository.findByCountry(country);
    }

    @Override
    public List<Hotel> getHotelsByCityAndCountry(String city, String country) {
        log.info("Fetching hotels by city: {} and country: {}", city, country);
        return hotelRepository.findByCityAndCountry(city, country);
    }

    @Override
    public List<Hotel> getHotelsByStatus(String status) {
        log.info("Fetching hotels by status: {}", status);
        return hotelRepository.findByStatus(status);
    }

    @Override
    public List<Hotel> getHotelsByRating(Double minRating) {
        log.info("Fetching hotels with rating >= {}", minRating);
        validateRating(minRating);
        return hotelRepository.findByRatingGreaterThanEqual(minRating);
    }

    @Override
    public List<Hotel> getHotelsByPriceRange(Double minPrice, Double maxPrice) {
        log.info("Fetching hotels with price between {} and {}", minPrice, maxPrice);
        if (minPrice == null || maxPrice == null || minPrice < 0 || maxPrice < 0) {
            throw new InvalidInputException("Price values must be positive");
        }
        return hotelRepository.findByPricePerNightBetween(minPrice, maxPrice);
    }

    @Override
    public List<Hotel> getHotelsWithAvailableRooms(Integer rooms) {
        log.info("Fetching hotels with available rooms > {}", rooms);
        if (rooms == null || rooms < 0) {
            throw new InvalidInputException("Room count must be non-negative");
        }
        return hotelRepository.findByAvailableRoomsGreaterThan(rooms);
    }

    @Override
    public long getTotalHotelCount() {
        long count = hotelRepository.count();
        log.info("Total hotel count: {}", count);
        return count;
    }

    // ==================== UPDATE ====================

    @Override
    public Hotel updateHotel(String id, Hotel hotelDetails) {
        log.info("Updating hotel with ID: {}", id);

        Hotel hotel = getHotelById(id);

        if (hotelDetails.getName() != null && !hotelDetails.getName().isEmpty()) {
            if (!hotelDetails.getName().equals(hotel.getName()) && hotelExistsByName(hotelDetails.getName())) {
                throw new DuplicateResourceException("Hotel with name " + hotelDetails.getName() + " already exists");
            }
            validateHotelName(hotelDetails.getName());
            hotel.setName(hotelDetails.getName());
        }

        if (hotelDetails.getLocation() != null && !hotelDetails.getLocation().isEmpty()) {
            hotel.setLocation(hotelDetails.getLocation());
        }

        if (hotelDetails.getCity() != null && !hotelDetails.getCity().isEmpty()) {
            hotel.setCity(hotelDetails.getCity());
        }

        if (hotelDetails.getCountry() != null && !hotelDetails.getCountry().isEmpty()) {
            hotel.setCountry(hotelDetails.getCountry());
        }

        if (hotelDetails.getPricePerNight() != null && hotelDetails.getPricePerNight() > 0) {
            validatePrice(hotelDetails.getPricePerNight());
            hotel.setPricePerNight(hotelDetails.getPricePerNight());
        }

        if (hotelDetails.getTotalRooms() != null && hotelDetails.getTotalRooms() > 0) {
            hotel.setTotalRooms(hotelDetails.getTotalRooms());
        }

        if (hotelDetails.getAvailableRooms() != null && hotelDetails.getAvailableRooms() >= 0) {
            hotel.setAvailableRooms(hotelDetails.getAvailableRooms());
        }

        if (hotelDetails.getRating() != null) {
            validateRating(hotelDetails.getRating());
            hotel.setRating(hotelDetails.getRating());
        }

        if (hotelDetails.getDescription() != null && !hotelDetails.getDescription().isEmpty()) {
            hotel.setDescription(hotelDetails.getDescription());
        }

        if (hotelDetails.getStatus() != null && !hotelDetails.getStatus().isEmpty()) {
            hotel.setStatus(hotelDetails.getStatus());
        }

        if (hotelDetails.getManager() != null && !hotelDetails.getManager().isEmpty()) {
            hotel.setManager(hotelDetails.getManager());
        }

        if (hotelDetails.getPhoneNumber() != null && !hotelDetails.getPhoneNumber().isEmpty()) {
            validatePhoneNumber(hotelDetails.getPhoneNumber());
            hotel.setPhoneNumber(hotelDetails.getPhoneNumber());
        }

        if (hotelDetails.getEmail() != null && !hotelDetails.getEmail().isEmpty()) {
            if (!hotelDetails.getEmail().equals(hotel.getEmail()) && hotelExistsByEmail(hotelDetails.getEmail())) {
                throw new DuplicateResourceException("Hotel with email " + hotelDetails.getEmail() + " already exists");
            }
            validateEmail(hotelDetails.getEmail());
            hotel.setEmail(hotelDetails.getEmail());
        }

        hotel.setUpdatedAt(System.currentTimeMillis());

        Hotel updatedHotel = hotelRepository.save(hotel);
        log.info("Hotel updated successfully with ID: {}", id);

        return updatedHotel;
    }

    @Override
    public Hotel updateHotelPrice(String id, Double price) {
        log.info("Updating hotel price for ID: {}", id);
        Hotel hotel = getHotelById(id);
        validatePrice(price);
        hotel.setPricePerNight(price);
        hotel.setUpdatedAt(System.currentTimeMillis());
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel updateHotelStatus(String id, String status) {
        log.info("Updating hotel status for ID: {}", id);
        Hotel hotel = getHotelById(id);
        if (status == null || status.isEmpty()) {
            throw new InvalidInputException("Status cannot be null or empty");
        }
        hotel.setStatus(status);
        hotel.setUpdatedAt(System.currentTimeMillis());
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel updateHotelRating(String id, Double rating) {
        log.info("Updating hotel rating for ID: {}", id);
        Hotel hotel = getHotelById(id);
        validateRating(rating);
        hotel.setRating(rating);
        hotel.setUpdatedAt(System.currentTimeMillis());
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel updateAvailableRooms(String id, Integer rooms) {
        log.info("Updating available rooms for hotel ID: {}", id);
        Hotel hotel = getHotelById(id);
        if (rooms == null || rooms < 0) {
            throw new InvalidInputException("Room count must be non-negative");
        }
        if (rooms > hotel.getTotalRooms()) {
            throw new InvalidInputException("Available rooms cannot exceed total rooms");
        }
        hotel.setAvailableRooms(rooms);
        hotel.setUpdatedAt(System.currentTimeMillis());
        return hotelRepository.save(hotel);
    }

    // ==================== DELETE ====================

    @Override
    public boolean deleteHotelById(String id) {
        log.info("Deleting hotel with ID: {}", id);

        if (!hotelExistsById(id)) {
            throw new HotelNotFoundException("Hotel not found with ID: " + id);
        }

        hotelRepository.deleteById(id);
        log.info("Hotel deleted successfully");
        return true;
    }

    @Override
    public boolean deleteHotelByName(String name) {
        log.info("Deleting hotel with name: {}", name);

        Hotel hotel = hotelRepository.findByName(name);
        if (hotel == null) {
            throw new HotelNotFoundException("Hotel not found with name: " + name);
        }

        hotelRepository.delete(hotel);
        log.info("Hotel deleted successfully");
        return true;
    }

    @Override
    public void deleteAllHotels() {
        log.info("Deleting all hotels");
        hotelRepository.deleteAll();
        log.info("All hotels deleted successfully");
    }

    // ==================== VALIDATION ====================

    @Override
    public boolean validateHotelName(String name) {
        if (name == null || name.isEmpty()) {
            throw new InvalidInputException("Hotel name cannot be null or empty");
        }
        if (name.length() < 2 || name.length() > 100) {
            throw new InvalidInputException("Hotel name must be between 2 and 100 characters");
        }
        return true;
    }

    @Override
    public boolean validateEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new InvalidInputException("Email cannot be null or empty");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidInputException("Invalid email format: " + email);
        }
        return true;
    }

    @Override
    public boolean validatePhoneNumber(String phone) {
        if (phone == null || phone.isEmpty()) {
            throw new InvalidInputException("Phone number cannot be null or empty");
        }
        if (!PHONE_PATTERN.matcher(phone).matches()) {
            throw new InvalidInputException("Phone number must be exactly 10 digits");
        }
        return true;
    }

    @Override
    public boolean validatePrice(Double price) {
        if (price == null || price <= 0) {
            throw new InvalidInputException("Price must be greater than 0");
        }
        return true;
    }

    @Override
    public boolean validateRating(Double rating) {
        if (rating == null) {
            throw new InvalidInputException("Rating cannot be null");
        }
        if (rating < 0 || rating > 5) {
            throw new InvalidInputException("Rating must be between 0 and 5");
        }
        return true;
    }

    // ==================== EXISTENCE CHECK ====================

    @Override
    public boolean hotelExistsById(String id) {
        return hotelRepository.existsById(id);
    }

    @Override
    public boolean hotelExistsByName(String name) {
        return hotelRepository.existsByName(name);
    }

    @Override
    public boolean hotelExistsByEmail(String email) {
        return hotelRepository.existsByEmail(email);
    }
}

