package com.internshipmatchingai.backend.security;

import com.internshipmatchingai.backend.entities.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {

    String generateToken(User user);

    String extractUsername(String token); // email in your case

    boolean isTokenValid(String token, UserDetails userDetails);
}
