package com.user.service.controller;

import com.user.service.model.User;
import com.user.service.service.UserServiceImpl;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@AllArgsConstructor
@Slf4j
public class UserController {

    private final UserServiceImpl userService;

    // ==================== CREATE ENDPOINTS ====================

    @PostMapping
    public ResponseEntity<Map<String, Object>> createUser(@RequestBody User user) {
        log.info("POST request to create user with email: {}", user.getEmail());
        User createdUser = userService.createUser(user);
        return buildSuccessResponse("User created successfully", createdUser, HttpStatus.CREATED);
    }

    // ==================== READ ENDPOINTS ====================

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUserById(@PathVariable long id) {
        log.info("GET request to fetch user by ID: {}", id);
        User user = userService.getUserById(id);
        return buildSuccessResponse("User retrieved successfully", user, HttpStatus.OK);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<Map<String, Object>> getUserByEmail(@PathVariable String email) {
        log.info("GET request to fetch user by email: {}", email);
        User user = userService.getUserByEmail(email);
        return buildSuccessResponse("User retrieved successfully", user, HttpStatus.OK);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<Map<String, Object>> getUserByPhone(@PathVariable long phone) {
        log.info("GET request to fetch user by phone: {}", phone);
        User user = userService.getUserByPhone(phone);
        return buildSuccessResponse("User retrieved successfully", user, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllUsers() {
        log.info("GET request to fetch all users");
        List<User> users = userService.getAllUsers();
        return buildSuccessResponse("Users retrieved successfully", users, HttpStatus.OK);
    }

    // ==================== UPDATE ENDPOINTS ====================

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(@PathVariable long id, @RequestBody User user) {
        log.info("PUT request to update user with ID: {}", id);
        User updatedUser = userService.updateUser(id, user);
        return buildSuccessResponse("User updated successfully", updatedUser, HttpStatus.OK);
    }

    @PatchMapping("/{id}/email")
    public ResponseEntity<Map<String, Object>> updateUserEmail(@PathVariable long id, @RequestParam String email) {
        log.info("PATCH request to update email for user ID: {}", id);
        User updatedUser = userService.updateUserEmail(id, email);
        return buildSuccessResponse("User email updated successfully", updatedUser, HttpStatus.OK);
    }

    @PatchMapping("/{id}/phone")
    public ResponseEntity<Map<String, Object>> updateUserPhone(@PathVariable long id, @RequestParam long phone) {
        log.info("PATCH request to update phone for user ID: {}", id);
        User updatedUser = userService.updateUserPhone(id, phone);
        return buildSuccessResponse("User phone updated successfully", updatedUser, HttpStatus.OK);
    }

    @PatchMapping("/{id}/password")
    public ResponseEntity<Map<String, Object>> updateUserPassword(@PathVariable long id, @RequestParam String password) {
        log.info("PATCH request to update password for user ID: {}", id);
        User updatedUser = userService.updateUserPassword(id, password);
        return buildSuccessResponse("User password updated successfully", updatedUser, HttpStatus.OK);
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<Map<String, Object>> updateUserRole(@PathVariable long id, @RequestParam String role) {
        log.info("PATCH request to update role for user ID: {}", id);
        User updatedUser = userService.updateUserRole(id, role);
        return buildSuccessResponse("User role updated successfully", updatedUser, HttpStatus.OK);
    }

    // ==================== DELETE ENDPOINTS ====================

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteUserById(@PathVariable long id) {
        log.info("DELETE request to delete user with ID: {}", id);
        userService.deleteUserById(id);
        return buildSuccessResponse("User deleted successfully", null, HttpStatus.OK);
    }

    @DeleteMapping("/email/{email}")
    public ResponseEntity<Map<String, Object>> deleteUserByEmail(@PathVariable String email) {
        log.info("DELETE request to delete user with email: {}", email);
        userService.deleteUserByEmail(email);
        return buildSuccessResponse("User deleted successfully", null, HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<Map<String, Object>> deleteAllUsers() {
        log.info("DELETE request to delete all users");
        userService.deleteAllUsers();
        return buildSuccessResponse("All users deleted successfully", null, HttpStatus.OK);
    }

    // ==================== SEARCH & FILTER ENDPOINTS ====================

    @GetMapping("/role/{role}")
    public ResponseEntity<Map<String, Object>> getUsersByRole(@PathVariable String role) {
        log.info("GET request to fetch users by role: {}", role);
        List<User> users = userService.getUsersByRole(role);
        return buildSuccessResponse("Users retrieved successfully", users, HttpStatus.OK);
    }

    @GetMapping("/exists/id/{id}")
    public ResponseEntity<Map<String, Object>> userExistsById(@PathVariable long id) {
        log.info("GET request to check if user exists with ID: {}", id);
        boolean exists = userService.userExistsById(id);
        return buildSuccessResponse("User existence check completed", Map.of("exists", exists), HttpStatus.OK);
    }

    @GetMapping("/exists/email/{email}")
    public ResponseEntity<Map<String, Object>> userExistsByEmail(@PathVariable String email) {
        log.info("GET request to check if user exists with email: {}", email);
        boolean exists = userService.userExistsByEmail(email);
        return buildSuccessResponse("User existence check completed", Map.of("exists", exists), HttpStatus.OK);
    }

    @GetMapping("/exists/phone/{phone}")
    public ResponseEntity<Map<String, Object>> userExistsByPhone(@PathVariable long phone) {
        log.info("GET request to check if user exists with phone: {}", phone);
        boolean exists = userService.userExistsByPhone(phone);
        return buildSuccessResponse("User existence check completed", Map.of("exists", exists), HttpStatus.OK);
    }

    @GetMapping("/count")
    public ResponseEntity<Map<String, Object>> getTotalUserCount() {
        log.info("GET request to get total user count");
        long count = userService.getTotalUserCount();
        return buildSuccessResponse("Total user count retrieved", Map.of("count", count), HttpStatus.OK);
    }

    // ==================== VALIDATION ENDPOINTS ====================

    @PostMapping("/validate/email")
    public ResponseEntity<Map<String, Object>> validateEmail(@RequestParam String email) {
        log.info("POST request to validate email: {}", email);
        boolean isValid = userService.validateUserEmail(email);
        return buildSuccessResponse("Email validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/password")
    public ResponseEntity<Map<String, Object>> validatePassword(@RequestParam String password) {
        log.info("POST request to validate password");
        boolean isValid = userService.validateUserPassword(password);
        return buildSuccessResponse("Password validation completed", Map.of("isValid", isValid), HttpStatus.OK);
    }

    @PostMapping("/validate/phone")
    public ResponseEntity<Map<String, Object>> validatePhone(@RequestParam long phone) {
        log.info("POST request to validate phone: {}", phone);
        boolean isValid = userService.validateUserPhone(phone);
        return buildSuccessResponse("Phone validation completed", Map.of("isValid", isValid), HttpStatus.OK);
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

    private ResponseEntity<Map<String, Object>> buildErrorResponse(String message, HttpStatus status) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("data", null);
        response.put("timestamp", System.currentTimeMillis());
        return new ResponseEntity<>(response, status);
    }
}
