package com.internshipmatchingai.backend.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "student_profiles")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    @NotNull(message = "User reference is required")
    private User user;

    @NotBlank(message = "University name is required")
    @Size(max = 100, message = "University name cannot exceed 100 characters")
    private String university;

    @NotBlank(message = "Study field is required")
    @Size(max = 100, message = "Study field cannot exceed 100 characters")
    private String fieldOfStudy;

    @NotNull(message = "Year of study is required")
    @Positive(message = "Year must be positive")
    private Integer year;

    @ElementCollection
    @CollectionTable(name = "student_skills", joinColumns = @JoinColumn(name = "student_id"))
    @Column(name = "skill")
    private List<@Size(max = 30, message = "Skill cannot exceed 30 characters") String> skills;

    @Size(max = 500, message = "Bio cannot exceed 500 characters")
    private String bio;

    @Size(max = 255)
    private String cvFilePath;
}

