package com.healthcare.analytics.controller;

import com.healthcare.analytics.model.Vital;
import com.healthcare.analytics.model.Patient;
import com.healthcare.analytics.service.VitalService;
import com.healthcare.analytics.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * REST controller for managing vitals.
 */
@RestController
@RequestMapping("/api/vitals")
public class VitalController {

    private final VitalService vitalService;
    private final PatientService patientService;

    public VitalController(VitalService vitalService, PatientService patientService) {
        this.vitalService = vitalService;
        this.patientService = patientService;
    }

    /**
     * Only doctors can add new vitals.
     */
    @PreAuthorize("hasRole('DOCTOR')")
    @PostMapping("/{patientId}")
    public ResponseEntity<Vital> addVital(@PathVariable Long patientId, @RequestBody Vital vital) {
        Optional<Patient> patient = patientService.findById(patientId);
        if (patient.isEmpty()) return ResponseEntity.notFound().build();

        vital.setPatient(patient.get());
        Vital saved = vitalService.saveVital(vital);
        return ResponseEntity.ok(saved);
    }

    /**
     * Doctors and admins can view all vitals for a patient.
     */
    @PreAuthorize("hasAnyRole('DOCTOR','ADMIN')")
    @GetMapping("/{patientId}")
    public ResponseEntity<List<Vital>> getVitalsByPatient(@PathVariable Long patientId) {
        Optional<Patient> patient = patientService.findById(patientId);
        if (patient.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(vitalService.getVitalsByPatient(patient.get()));
    }

    /**
     * Admins can view all vitals.
     */
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<Vital>> getAllVitals() {
        return ResponseEntity.ok(vitalService.getAllVitals());
    }
}
