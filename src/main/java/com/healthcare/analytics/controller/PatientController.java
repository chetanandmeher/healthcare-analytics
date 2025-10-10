package com.healthcare.analytics.controller;

import com.healthcare.analytics.dto.PatientResponseDTO;
import com.healthcare.analytics.dto.UserSummaryDTO;
import com.healthcare.analytics.model.Patient;
import com.healthcare.analytics.model.User;
import com.healthcare.analytics.service.PatientService;
import com.healthcare.analytics.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

/**
 * @author Chetanand Meher
 */
@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;
    private final UserService userService;

    public PatientController(PatientService patientService, UserService userService) {
        this.patientService = patientService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> addPatient(@RequestBody Patient patient) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        // 🩺 Fetch the doctor by email
        User doctor = userService.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // ✅ Get a managed reference (attached entity)
        User managedDoctor = userService.getReferenceById(doctor.getId());

        // 🔗 Link patient with managed doctor
        patient.setUser(managedDoctor);

        // 💾 Save patient
        Patient saved = patientService.savePatient(patient);

        // 🧩 Build response DTO
        UserSummaryDTO userSummary = new UserSummaryDTO(
                managedDoctor.getId(),
                managedDoctor.getName(),
                managedDoctor.getRole()
        );

        PatientResponseDTO response = new PatientResponseDTO(
                saved.getId(),
                saved.getName(),
                saved.getAge(),
                saved.getGender(),
                userSummary
        );

        return ResponseEntity.ok(response);
    }


}
