package com.healthcare.analytics.service;

import com.healthcare.analytics.model.User;
import com.healthcare.analytics.repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for managing user-related business operations.
 * <p>
 * Handles user registration, retrieval, and existence checks.
 * @author Chetanand Meher
 */
@Service
public class UserService {
    @PersistenceContext
    private EntityManager entityManager;

    private final UserRepository userRepository;

    /**
     * Constructor for dependency injection.
     *
     * @param userRepository the repository used to manage users
     */
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Saves a new user to the database.
     *
     * @param user the user to save
     * @return the saved {@link User} entity
     */
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    /**
     * Finds a user by email address.
     *
     * @param email the email address to search for
     * @return an {@link Optional} containing the user if found
     */
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    /**
     * Retrieves all users from the system.
     *
     * @return a list of all {@link User} entities
     */
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    /**
     * Checks if a user exists with the provided email address.
     *
     * @param email the email to check
     * @return true if user exists, false otherwise
     */
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }


    public User getReferenceById(Long id) {
        return entityManager.getReference(User.class, id);
    }

}


