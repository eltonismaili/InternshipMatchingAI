package com.internshipmatchingai.backend.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompanyDto {

    private Long id;

    @NotBlank(message = "Company name is required")
    @Size(min = 2, max = 100, message = "Company name must be 2–100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid company email")
    private String email;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 300, message = "Description must be 10–300 characters")
    private String description;

    @NotBlank(message = "Location is required")
    @Size(min = 2, max = 100)
    private String location;

    @NotBlank(message = "Industry is required")
    @Size(max = 100)
    private String industry;
}
