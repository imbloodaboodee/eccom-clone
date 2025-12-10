package com.ecom.common_lib.security;

public interface TokenValidator {

    /**
     * Validates if the given token is valid
     *
     * @param token JWT token to validate
     * @return true if token is valid, false otherwise
     */
    boolean validateToken(String token);

    /**
     * Extracts user ID from the token
     *
     * @param token JWT token
     * @return user ID if token is valid, null otherwise
     */
    Long getUserIdFromToken(String token);

    /**
     * Extracts token from Authorization header
     *
     * @param authHeader Authorization header value
     * @return extracted token or null if invalid format
     */
    String extractTokenFromHeader(String authHeader);

    /**
     * Checks if user is still active
     *
     * @param userId user ID to check
     * @return true if user is active, false otherwise
     */
    boolean isUserActive(Long userId);

    /**
     * Extracts username from JWT token
     *
     * @param token JWT token
     * @return username if token is valid, null otherwise
     */
    default String getUsernameFromToken(String token) {
        return null;
    }
}
