package com.internshipmatchingai.backend.dtos;


import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {

    private Long id;

    @NotBlank(message = "Full name is required")
    @Size(min = 3, max = 50, message = "Name must be between 3–50 characters")
    private String fullName;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    @NotBlank(message = "Role is required")
    @Pattern(regexp = "STUDENT|COMPANY|ADMIN", message = "Role must be STUDENT, COMPANY or ADMIN")
    private String role;

    @Size(max = 200, message = "Skills list must not exceed 200 characters")
    private String skills;

    @PositiveOrZero(message = "Experience years cannot be negative")
    private int experienceYears;

}
