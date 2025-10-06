package com.healthcare.analytics.repository;

import com.healthcare.analytics.model.Vital;
import com.healthcare.analytics.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for managing {@link Vital} entities.
 * <p>
 * Provides CRUD operations and custom queries for patient vital records.
 * @author Chetanand Meher
 */
@Repository
public interface VitalRepository extends JpaRepository<Vital, Long> {

    /**
     * Finds all vital records for a specific {@link Patient}.
     *
     * @param patient the patient whose vitals are being retrieved
     * @return a list of {@link Vital} records belonging to the specified patient
     */
    List<Vital> findByPatient(Patient patient);
}
