package com.internshipmatchingai.backend.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "companies")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    @NotNull(message = "User reference is required")
    private User user;

    @NotBlank(message = "Company name is required")
    @Size(min = 2, max = 100)
    private String companyName;

    @NotBlank(message = "Industry is required")
    @Size(max = 100)
    private String industry;

    @NotBlank(message = "Company description is required")
    @Size(max = 500)
    private String description;

    @NotBlank(message = "Location is required")
    @Size(max = 100)
    private String location;
}
