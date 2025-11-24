package com.internshipmatchingai.backend.dtos;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class ApplicationDto {

    private Long id;

    @NotNull(message = "Student id is required")
    private Long studentId;

    @NotNull(message = "Internship id is required")
    private Long internshipId;

    @NotBlank(message = "Application message cannot be empty")
    @Size(min = 10, max = 300)
    private String message;

    @Pattern(regexp = "PENDING|ACCEPTED|REJECTED",
            message = "Status must be PENDING, ACCEPTED or REJECTED")
    private String status = "PENDING";

}
