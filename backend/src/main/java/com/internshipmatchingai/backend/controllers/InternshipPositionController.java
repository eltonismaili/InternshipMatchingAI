package com.internshipmatchingai.backend.controllers;

import com.internshipmatchingai.backend.dtos.InternshipDto;
import com.internshipmatchingai.backend.services.InternshipPositionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/internships")
@RequiredArgsConstructor
public class InternshipPositionController {

    private final InternshipPositionService internshipPositionService;

    // Create internship for a company
    @PostMapping("/company/{companyId}")
    public ResponseEntity<InternshipDto> createForCompany(@PathVariable Long companyId,
                                                          @Valid @RequestBody InternshipDto dto) {
        return ResponseEntity.ok(internshipPositionService.createForCompany(companyId, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InternshipDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(internshipPositionService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<InternshipDto>> getAll() {
        return ResponseEntity.ok(internshipPositionService.getAll());
    }

    @GetMapping("/company/{companyId}")
    public ResponseEntity<List<InternshipDto>> getByCompany(@PathVariable Long companyId) {
        return ResponseEntity.ok(internshipPositionService.getByCompany(companyId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<InternshipDto> update(@PathVariable Long id,
                                                @Valid @RequestBody InternshipDto dto) {
        return ResponseEntity.ok(internshipPositionService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        internshipPositionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
