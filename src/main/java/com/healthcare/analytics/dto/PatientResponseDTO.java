package com.healthcare.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * @author Chetanand Meher
 */
@Getter
@Setter
@AllArgsConstructor
public class PatientResponseDTO {
    private Long id;
    private String name;
    private int age;
    private String gender;
    private UserSummaryDTO user;
}
