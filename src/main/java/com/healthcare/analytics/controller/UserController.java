package com.healthcare.analytics.controller;

import com.healthcare.analytics.model.User;
import com.healthcare.analytics.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing {@link User} entities.
 * @author Chetanand Meher
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    /**
     * Constructor-based dependency injection.
     *
     * @param userService the service that manages user data
     * @param passwordEncoder the encoder used to hash passwords
     */
    public UserController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registers a new user (with encrypted password).
     *
     * @param user the user to register
     * @return saved {@link User} entity
     */
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        System.out.println("🟢 UserController.registerUser() reached for: " + user.getEmail());

        if (userService.existsByEmail(user.getEmail())) {
            return ResponseEntity.badRequest().build();
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        // default role if not specified
        if (user.getRole() == null) {
            user.setRole("PATIENT");
        }

        User savedUser = userService.saveUser(user);
        return ResponseEntity.ok(savedUser);
    }


    /**
     * Retrieves all users.
     *
     * @return list of all {@link User} entities
     */
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    /**
     * Retrieves a user by email.
     *
     * @param email the email address
     * @return user if found
     */
    @GetMapping("/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        Optional<User> user = userService.findByEmail(email);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }


}
