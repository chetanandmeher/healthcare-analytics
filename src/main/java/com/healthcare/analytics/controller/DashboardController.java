package com.healthcare.analytics.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author Chetanand Meher
 */
@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @GetMapping("/summary")
    public Map<String, Object> getSummary() {
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalPatients", 120);
        summary.put("totalDoctors", 15);
        summary.put("activeAppointments", 8);
        return summary;
    }

    @GetMapping("/patient-trend")
    public List<Map<String, Object>> getPatientTrend() {
        return List.of(
                Map.of("month", "Jan", "count", 15),
                Map.of("month", "Feb", "count", 22),
                Map.of("month", "Mar", "count", 35),
                Map.of("month", "Apr", "count", 28),
                Map.of("month", "May", "count", 42)
        );
    }

    @GetMapping("/disease-distribution")
    public List<Map<String, Object>> getDiseaseDistribution() {
        return List.of(
                Map.of("disease", "Diabetes", "count", 30),
                Map.of("disease", "Hypertension", "count", 20),
                Map.of("disease", "Cardiac Issues", "count", 15),
                Map.of("disease", "Asthma", "count", 10),
                Map.of("disease", "Others", "count", 25)
        );
    }

    @GetMapping("/doctor-performance")
    public List<Map<String, Object>> getDoctorPerformance() {
        return List.of(
                Map.of("name", "Dr. Meera", "count", 40),
                Map.of("name", "Dr. Rahul", "count", 28),
                Map.of("name", "Dr. Singh", "count", 22),
                Map.of("name", "Dr. Patel", "count", 18)
        );
    }
}
