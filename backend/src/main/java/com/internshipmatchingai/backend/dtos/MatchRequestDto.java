package com.internshipmatchingai.backend.dtos;


import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatchRequestDto {

    @NotNull(message = "studentId is required")
    private Long studentId;

    @NotNull(message = "internshipId is required")
    private Long internshipId;
}
