package com.healthcare.analytics.service;

import com.healthcare.analytics.model.Patient;
import com.healthcare.analytics.model.User;
import com.healthcare.analytics.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service class for handling business logic related to patients.
 * @author Chetanand Meher
 */
@Service
public class    PatientService {

    private final PatientRepository patientRepository;

    /**
     * Constructor for dependency injection.
     *
     * @param patientRepository the repository used to manage patients
     */
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    /**
     * Registers or updates a patient in the system.
     *
     * @param patient the patient to save
     * @return the saved {@link Patient} entity
     */
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    /**
     * Retrieves a list of all patients.
     *
     * @return a list of {@link Patient} entities
     */
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    /**
     * Finds a patient by their associated user.
     *
     * @param user the {@link User} associated with the patient
     * @return an {@link Optional} containing the patient if found
     */
    public Optional<Patient> findByUser(User user) {
        return patientRepository.findByUser(user);
    }

    /**
     * Retrieves a patient by ID.
     *
     * @param id the patient ID
     * @return an {@link Optional} containing the patient if found
     */
    public Optional<Patient> findById(Long id) {
        return patientRepository.findById(id);
    }
}
