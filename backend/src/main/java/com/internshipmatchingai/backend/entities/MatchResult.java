package com.internshipmatchingai.backend.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "match_results")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatchResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student profile reference is required")
    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentProfile student;

    @NotNull(message = "Internship reference is required")
    @ManyToOne
    @JoinColumn(name = "internship_id")
    private InternshipPosition internship;

    @NotNull(message = "Match score is required")
    @Min(value = 0, message = "Match score must be >= 0")
    @Max(value = 100, message = "Match score must be <= 100")
    private Integer score;

    @Size(max = 500, message = "AI explanation cannot exceed 500 characters")
    private String aiExplanation;
}
