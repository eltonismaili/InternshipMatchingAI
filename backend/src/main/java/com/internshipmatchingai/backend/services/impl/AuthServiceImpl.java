package com.internshipmatchingai.backend.services.impl;

import com.internshipmatchingai.backend.dtos.auth.AuthResponseDto;
import com.internshipmatchingai.backend.dtos.auth.LoginRequestDto;
import com.internshipmatchingai.backend.dtos.auth.RegisterRequestDto;
import com.internshipmatchingai.backend.entities.User;
import com.internshipmatchingai.backend.exceptions.ResourceNotFoundException;
import com.internshipmatchingai.backend.repositories.UserRepository;
import com.internshipmatchingai.backend.security.JwtService;
import com.internshipmatchingai.backend.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    @Override
    public AuthResponseDto register(RegisterRequestDto request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = User.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(User.Role.valueOf(request.getRole()))
                .build();

        userRepository.save(user);

        String token = jwtService.generateToken(user);

        return new AuthResponseDto(token, "Bearer");
    }

    @Override
    public AuthResponseDto login(LoginRequestDto request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        String token = jwtService.generateToken(user);

        return new AuthResponseDto(token, "Bearer");
    }
}
