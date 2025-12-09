package com.ecom.common_lib.security;

import org.springframework.stereotype.Service;

@Service
public class TokenValidatorImpl implements TokenValidator{
    @Override
    public boolean validateToken(String token) {
        return false;
    }

    @Override
    public Long getUserIdFromToken(String token) {
        return 0L;
    }

    @Override
    public String extractTokenFromHeader(String authHeader) {
        return "";
    }

    @Override
    public boolean isUserActive(Long userId) {
        return false;
    }

    @Override
    public String getUsernameFromToken(String token) {
        return TokenValidator.super.getUsernameFromToken(token);
    }
}
