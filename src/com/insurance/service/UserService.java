package com.insurance.service;

import java.util.List;

import com.insurance.enums.Role;
import com.insurance.enums.UserStatus;
import com.insurance.model.User;
import com.insurance.repository.UserRepository;
import com.insurance.util.IdGenerator;
import com.insurance.util.PasswordUtil;

public class UserService {
	private final UserRepository userRepository;

    // Constructor-based dependency injection
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Register customer
    public User registerCustomer(
            String name,
            String email,
            String phone,
            String username,
            String password) {

        validateRegistration(name, email, phone,
                username, password);

        User user = new User(
                IdGenerator.generateUserId(),
                name.trim(),
                email.trim(),
                phone.trim(),
                username.trim(),
                PasswordUtil.hashPassword(password),
                Role.CUSTOMER,
                UserStatus.ACTIVE
        );

        userRepository.save(user);

        return user;
    }

    // Initialize default admin
    public void initializeAdmin(String password) {

        if (userRepository.findByUsername("admin").isPresent()) {
            return;
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Admin password must contain at least 8 characters");
        }

        User admin = new User(
                IdGenerator.generateUserId(),
                "System Administrator",
                "admin@example.com",
                "",
                "admin",
                PasswordUtil.hashPassword(password),
                Role.ADMIN,
                UserStatus.ACTIVE
        );

        userRepository.save(admin);
    }

    // Login
    public User login(String username, String password) {

        if (username == null || password == null) {
            throw new IllegalArgumentException(
                    "Username and password are required");
        }

        User user = userRepository
                .findByUsername(username.trim())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid username or password"));

        if (!PasswordUtil.verifyPassword(
                password, user.getPassword())) {

            throw new IllegalArgumentException(
                    "Invalid username or password");
        }

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Your account is inactive");
        }

        return user;
    }

    // Retrieve all customers (admin only)
    public List<User> getAllCustomers(User loggedInUser) {

        if (loggedInUser == null
                || loggedInUser.getRole() != Role.ADMIN
                || loggedInUser.getStatus() != UserStatus.ACTIVE) {

            throw new SecurityException("Access denied");
        }

        return userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.CUSTOMER)
                .toList();
    }

    // Registration validation
    private void validateRegistration(
            String name,
            String email,
            String phone,
            String username,
            String password) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Name is required");
        }

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException(
                    "Invalid email address");
        }

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException(
                    "Phone number is required");
        }

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException(
                    "Username is required");
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters");
        }

        if (userRepository.findByUsername(
                username.trim()).isPresent()) {

            throw new IllegalArgumentException(
                    "Username already exists");
        }
    }

}
