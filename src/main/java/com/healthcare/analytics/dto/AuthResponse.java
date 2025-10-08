package com.healthcare.analytics.dto;

import lombok.*;

/**
 * DTO for authentication responses.
 * @author Chetanand Meher
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {
    private String token;
}
