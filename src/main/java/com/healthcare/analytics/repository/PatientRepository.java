package com.healthcare.analytics.repository;

import com.healthcare.analytics.model.Patient;
import com.healthcare.analytics.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for managing {@link Patient} entities.
 * <p>
 * Provides database operations and custom queries related to patients.
 * @author Chetanand Meher
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    /**
     * Finds a patient by the associated {@link User}.
     *
     * @param user the {@link User} associated with the patient
     * @return an {@link Optional} containing the {@link Patient} if found, or empty if not
     */
    Optional<Patient> findByUser(User user);
}
