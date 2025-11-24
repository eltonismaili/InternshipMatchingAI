package com.internshipmatchingai.backend.dtos;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfileDto {

    private Long id;

    @NotNull(message = "User id is required")
    private Long userId;

    @NotBlank(message = "University is required")
    @Size(max = 100, message = "University name cannot exceed 100 characters")
    private String university;

    @NotBlank(message = "Field of study is required")
    @Size(max = 100, message = "Field of study cannot exceed 100 characters")
    private String fieldOfStudy;

    @NotNull(message = "Year of study is required")
    @Positive(message = "Year must be positive")
    private Integer year;

    @NotNull(message = "Skills are required")
    @Size(min = 1, message = "At least 1 skill is required")
    private List<@Size(max = 30, message = "Each skill cannot exceed 30 characters") String> skills;

    @Size(max = 500, message = "Bio cannot exceed 500 characters")
    private String bio;

    @Size(max = 255)
    private String cvFilePath;
}
