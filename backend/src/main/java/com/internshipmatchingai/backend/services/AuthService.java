package com.internshipmatchingai.backend.services;

import com.internshipmatchingai.backend.dtos.auth.AuthResponseDto;
import com.internshipmatchingai.backend.dtos.auth.LoginRequestDto;
import com.internshipmatchingai.backend.dtos.auth.RegisterRequestDto;

public interface AuthService {

    AuthResponseDto register(RegisterRequestDto request);

    AuthResponseDto login(LoginRequestDto request);
}
