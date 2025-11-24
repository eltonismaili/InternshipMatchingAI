package com.internshipmatchingai.backend.dtos.auth;


import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponseDto {

    private String token;

    private String tokenType = "Bearer";
}
