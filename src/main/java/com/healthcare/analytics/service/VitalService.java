package com.healthcare.analytics.service;

import com.healthcare.analytics.model.Vital;
import com.healthcare.analytics.model.Patient;
import com.healthcare.analytics.repository.VitalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing patient vital records.
 * <p>
 * Handles CRUD operations and retrieval of vitals for analytics.
 * @author Chetanand Meher
 */
@Service
public class VitalService {

    private final VitalRepository vitalRepository;

    /**
     * Constructor for dependency injection.
     *
     * @param vitalRepository the repository for accessing vitals
     */
    public VitalService(VitalRepository vitalRepository) {
        this.vitalRepository = vitalRepository;
    }

    /**
     * Saves a new vital record.
     *
     * @param vital the vital record to save
     * @return the saved {@link Vital} entity
     */
    public Vital saveVital(Vital vital) {
        return vitalRepository.save(vital);
    }

    /**
     * Retrieves all vitals for a specific patient.
     *
     * @param patient the patient whose vitals are retrieved
     * @return a list of {@link Vital} records
     */
    public List<Vital> getVitalsByPatient(Patient patient) {
        return vitalRepository.findByPatient(patient);
    }

    /**
     * Retrieves all vitals across all patients.
     *
     * @return a list of all {@link Vital} records
     */
    public List<Vital> getAllVitals() {
        return vitalRepository.findAll();
    }
}
