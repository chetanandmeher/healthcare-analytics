package com.healthcare.analytics.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * Utility class for generating and validating JWT tokens.
 * @author Chetanand Meher
 */
@Component
public class JwtUtil {

    // ✅ Secret key (must be at least 32 characters for HS256)
    private static final String SECRET_KEY = "ThisIsASecretKeyForJwtHealthcareApp123456789";
    private static final long EXPIRATION_TIME = 86400000; // 24 hours

    private final Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

    /**
     * Generates a JWT token for the given username.
     *
     * @param username the email/username
     * @return signed JWT token
     */
    public String generateToken(String username) {
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Extracts username (subject) from token.
     *
     * @param token the JWT token
     * @return username (subject)
     */
    public String extractUsername(String token) {
        return parseClaims(token).getBody().getSubject();
    }

    /**
     * Validates token and ensures signature + expiration are valid.
     *
     * @param token the token
     * @param username username to validate against
     * @return true if valid, false otherwise
     */
    public boolean validateToken(String token, String username) {
        try {
            String extractedUsername = extractUsername(token);
            return extractedUsername.equals(username) && !isTokenExpired(token);
        } catch (JwtException e) {
            System.err.println("JWT validation failed: " + e.getMessage());
            return false;
        }
    }

    /**
     * Checks if token is expired.
     */
    private boolean isTokenExpired(String token) {
        return parseClaims(token).getBody().getExpiration().before(new Date());
    }

    private Jws<Claims> parseClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token);
    }
}
