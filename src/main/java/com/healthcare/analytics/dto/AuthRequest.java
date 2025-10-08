package com.healthcare.analytics.dto;

import lombok.*;

/**
 * DTO for login requests.
 * @author Chetanand Meher
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthRequest {
    private String email;
    private String password;
}
