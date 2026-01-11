package com.user.service.service;

import com.user.service.exception.InvalidInputException;
import com.user.service.exception.UserNotFoundException;
import com.user.service.model.User;
import com.user.service.repository.UserRepo;
import com.user.service.service.impl.IHotelServiceClient;
import com.user.service.service.impl.IRatingServiceClient;
import com.user.service.service.impl.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
@Slf4j
@AllArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final IRatingServiceClient ratingClient;
    private final IHotelServiceClient hotelClient;

    public UserServiceImpl(IRatingServiceClient ratingClient,
                           IHotelServiceClient hotelClient,UserRepo userRepo) {
        this.ratingClient = ratingClient;
        this.hotelClient = hotelClient;
        this.userRepo = userRepo;
    }
    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    // ==================== CREATE OPERATIONS ====================

    @Override
    public User createUser(User user) {
        log.info("Creating new user with email: {}", user.getEmail());

        if (userExistsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("User with email " + user.getEmail() + " already exists");
        }

        if (userExistsByPhone(user.getPhone())) {
            throw new IllegalArgumentException("User with phone " + user.getPhone() + " already exists");
        }

        validateUserEmail(user.getEmail());
        validateUserPassword(user.getPassword());
        validateUserPhone(user.getPhone());

        User savedUser = userRepo.save(user);
        log.info("User created successfully with ID: {}", savedUser.getId());

        return savedUser;
    }

    // ==================== READ OPERATIONS ====================

    @Override
    @Transactional(readOnly = true)
    public User getUserById(long id) {
        log.info("Fetching user by ID: {}", id);
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> getUserByIdOptional(long id) {
        log.info("Fetching user by ID (optional): {}", id);
        return userRepo.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserByEmail(String email) {
        log.info("Fetching user by email: {}", email);
        User user = userRepo.findByEmail(email);
        if (user == null) {
            throw new RuntimeException("User not found with email: " + email);
        }
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public User getUserByPhone(long phone) {
        log.info("Fetching user by phone: {}", phone);
        User user = userRepo.findByPhone(phone);
        if (user == null) {
            throw new UserNotFoundException("User not found with phone: " + phone);
        }
        return user;
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        log.info("Fetching all users");
        return userRepo.findAll();
    }

    // ==================== UPDATE OPERATIONS ====================

    @Override
    public User updateUser(long id, User userDetails) {
        log.info("Updating user with ID: {}", id);

        User user = getUserById(id);

        if (userDetails.getName() != null && !userDetails.getName().isEmpty()) {
            user.setName(userDetails.getName());
        }

        if (userDetails.getEmail() != null && !userDetails.getEmail().isEmpty()) {
            if (!userDetails.getEmail().equals(user.getEmail()) && userExistsByEmail(userDetails.getEmail())) {
                throw new IllegalArgumentException("User with email " + userDetails.getEmail() + " already exists");
            }
            validateUserEmail(userDetails.getEmail());
            user.setEmail(userDetails.getEmail());
        }

        if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
            validateUserPassword(userDetails.getPassword());
            user.setPassword(userDetails.getPassword());
        }

        if (userDetails.getPhone() != 0) {
            if (userDetails.getPhone() != user.getPhone() && userExistsByPhone(userDetails.getPhone())) {
                throw new IllegalArgumentException("User with phone " + userDetails.getPhone() + " already exists");
            }
            validateUserPhone(userDetails.getPhone());
            user.setPhone(userDetails.getPhone());
        }

        if (userDetails.getRole() != null && !userDetails.getRole().isEmpty()) {
            user.setRole(userDetails.getRole());
        }

        User updatedUser = userRepo.save(user);
        log.info("User updated successfully with ID: {}", id);

        return updatedUser;
    }

    @Override
    public User updateUserEmail(long id, String email) {
        log.info("Updating email for user ID: {}", id);

        User user = getUserById(id);

        if (userExistsByEmail(email) && !email.equals(user.getEmail())) {
            throw new IllegalArgumentException("User with email " + email + " already exists");
        }

        validateUserEmail(email);
        user.setEmail(email);

        User updatedUser = userRepo.save(user);
        log.info("User email updated successfully");

        return updatedUser;
    }

    @Override
    public User updateUserPhone(long id, long phone) {
        log.info("Updating phone for user ID: {}", id);

        User user = getUserById(id);

        if (userExistsByPhone(phone) && phone != user.getPhone()) {
            throw new IllegalArgumentException("User with phone " + phone + " already exists");
        }

        validateUserPhone(phone);
        user.setPhone(phone);

        User updatedUser = userRepo.save(user);
        log.info("User phone updated successfully");

        return updatedUser;
    }

    @Override
    public User updateUserPassword(long id, String password) {
        log.info("Updating password for user ID: {}", id);

        User user = getUserById(id);
        validateUserPassword(password);
        user.setPassword(password);

        User updatedUser = userRepo.save(user);
        log.info("User password updated successfully");

        return updatedUser;
    }

    @Override
    public User updateUserRole(long id, String role) {
        log.info("Updating role for user ID: {}", id);

        User user = getUserById(id);
        user.setRole(role);

        User updatedUser = userRepo.save(user);
        log.info("User role updated successfully");

        return updatedUser;
    }

    // ==================== DELETE OPERATIONS ====================

    @Override
    public boolean deleteUserById(long id) {
        log.info("Deleting user with ID: {}", id);

        if (userExistsById(id)) {
            userRepo.deleteById(id);
            log.info("User deleted successfully");
            return true;
        }

        log.warn("User not found with ID: {}", id);
        return false;
    }

    @Override
    public void deleteAllUsers() {
        log.warn("Deleting all users");
        userRepo.deleteAll();
        log.info("All users deleted successfully");
    }

    @Override
    public boolean deleteUserByEmail(String email) {
        log.info("Deleting user with email: {}", email);

        User user = userRepo.findByEmail(email);

        if (user == null) {
            throw new UserNotFoundException("User not found with email: " + email);
        }

        userRepo.delete(user);
        log.info("User deleted successfully");
        return true;
    }


    // ==================== SEARCH & FILTER OPERATIONS ====================

    @Override
    @Transactional(readOnly = true)
    public List<User> getUsersByRole(String role) {
        log.info("Fetching users by role: {}", role);
        return userRepo.findAll().stream()
                .filter(user -> user.getRole() != null && user.getRole().equals(role))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean userExistsById(long id) {
        return userRepo.existsById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean userExistsByEmail(String email) {
        return userRepo.findByEmail(email) != null;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean userExistsByPhone(long phone) {
        return userRepo.findByPhone(phone) != null;
    }

    @Override
    @Transactional(readOnly = true)
    public long getTotalUserCount() {
        long count = userRepo.count();
        log.info("Total user count: {}", count);
        return count;
    }

    // ==================== VALIDATION OPERATIONS ====================

    @Override
    public boolean validateUserEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new InvalidInputException("Email cannot be null or empty");
        }

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidInputException("Invalid email format: " + email);
        }

        return true;
    }

    @Override
    public boolean validateUserPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new InvalidInputException("Password cannot be null or empty");
        }

        if (password.length() < 6) {
            throw new InvalidInputException("Password must be at least 6 characters long");
        }

        return true;
    }

    @Override
    public boolean validateUserPhone(long phone) {
        String phoneStr = String.valueOf(Math.abs(phone));

        if (phoneStr.length() != 10) {
            throw new InvalidInputException("Phone number must be exactly 10 digits");
        }

        if (phone <= 0) {
            throw new InvalidInputException("Phone number must be positive");
        }

        return true;
    }

}

