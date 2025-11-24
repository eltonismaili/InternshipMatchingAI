package com.internshipmatchingai.backend.controllers;

import com.internshipmatchingai.backend.dtos.CompanyDto;
import com.internshipmatchingai.backend.services.CompanyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/companies")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    // Create company profile for a user (role COMPANY)
    @PostMapping("/user/{userId}")
    public ResponseEntity<CompanyDto> createForUser(@PathVariable Long userId,
                                                    @Valid @RequestBody CompanyDto dto) {
        return ResponseEntity.ok(companyService.createForUser(userId, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.getById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<CompanyDto> getByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(companyService.getByUserId(userId));
    }

    @GetMapping
    public ResponseEntity<List<CompanyDto>> getAll() {
        return ResponseEntity.ok(companyService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyDto> update(@PathVariable Long id,
                                             @Valid @RequestBody CompanyDto dto) {
        return ResponseEntity.ok(companyService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        companyService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
