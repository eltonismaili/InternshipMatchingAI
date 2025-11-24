package com.internshipmatchingai.backend.entities;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "internship_positions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InternshipPosition {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Company reference is required")
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @NotBlank(message = "Title is required")
    @Size(min = 2, max = 100)
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 1000)
    private String description;

    @ElementCollection
    @CollectionTable(name = "internship_required_skills", joinColumns = @JoinColumn(name = "internship_id"))
    @Column(name = "skill")
    private List<
            @Size(max = 30, message = "Skill cannot exceed 30 characters")
                    String> requiredSkills;

    @NotBlank(message = "Location is required")
    @Size(max = 100)
    private String location;

    @NotNull(message = "Position type is required")
    @Enumerated(EnumType.STRING)
    private Type type;

    public enum Type {
        ONSITE,
        REMOTE,
        HYBRID
    }
}
