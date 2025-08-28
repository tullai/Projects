package com.service.inventory.service;

import org.springframework.security.core.userdetails.UserDetails;

public interface MyTokenService {
    public String generateToken(String username, String roleType);
    public boolean validateToken(String token, UserDetails userDetails);

    String extractUserName(String token);
}
