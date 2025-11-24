package com.internshipmatchingai.backend.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InternshipDto {

    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 3, max = 100)
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 20, max = 500)
    private String description;

    @NotBlank(message = "Required skills cannot be empty")
    @Size(min = 3, max = 200)
    private String requiredSkills;

    @Positive(message = "Duration must be positive (in months)")
    private int durationMonths;

    @NotBlank(message = "Location is required")
    private String location;

    @NotNull(message = "Company id is required")
    private Long companyId;

    @NotBlank(message = "Type is required")
    @Pattern(regexp = "ONSITE|REMOTE|HYBRID",
            message = "Type must be ONSITE, REMOTE or HYBRID")
    private String type;

}
