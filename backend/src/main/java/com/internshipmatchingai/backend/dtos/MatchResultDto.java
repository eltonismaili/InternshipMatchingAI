package com.internshipmatchingai.backend.dtos;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchResultDto {

    private Long id;

    @NotNull(message = "studentId is required")
    private Long studentId;

    @NotNull(message = "internshipId is required")
    private Long internshipId;

    @NotNull(message = "score is required")
    @Min(value = 0, message = "score must be >= 0")
    @Max(value = 100, message = "score must be <= 100")
    private Integer score;

    @Size(max = 1000, message = "AI explanation cannot exceed 1000 characters")
    private String aiExplanation;

    /**
     * Populated on server when match is created
     */
    private LocalDateTime createdAt;
}

