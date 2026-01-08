package com.user.service.service.impl;

import com.user.service.model.User;
import java.util.List;
import java.util.Optional;

public interface UserService {

    // Create Operations
    User createUser(User user);

    // Read Operations
    User getUserById(long id);
    Optional<User> getUserByIdOptional(long id);
    User getUserByEmail(String email);
    User getUserByPhone(long phone);
    List<User> getAllUsers();

    // Update Operations
    User updateUser(long id, User user);
    User updateUserEmail(long id, String email);
    User updateUserPhone(long id, long phone);
    User updateUserPassword(long id, String password);
    User updateUserRole(long id, String role);

    // Delete Operations
    boolean deleteUserById(long id);
    void deleteAllUsers();
    boolean deleteUserByEmail(String email);

    // Search & Filter Operations
    List<User> getUsersByRole(String role);
    boolean userExistsById(long id);
    boolean userExistsByEmail(String email);
    boolean userExistsByPhone(long phone);
    long getTotalUserCount();

    // Validation Operations
    boolean validateUserEmail(String email);
    boolean validateUserPassword(String password);
    boolean validateUserPhone(long phone);

}
