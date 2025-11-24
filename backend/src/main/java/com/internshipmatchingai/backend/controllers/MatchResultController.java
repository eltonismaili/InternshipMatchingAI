package com.internshipmatchingai.backend.controllers;

import com.internshipmatchingai.backend.dtos.MatchResultDto;
import com.internshipmatchingai.backend.services.MatchResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/match-results")
@RequiredArgsConstructor
public class MatchResultController {

    private final MatchResultService matchResultService;

    @PostMapping
    public ResponseEntity<MatchResultDto> create(@Valid @RequestBody MatchResultDto dto) {
        return ResponseEntity.ok(matchResultService.create(dto));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<MatchResultDto>> getByStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(matchResultService.getByStudent(studentId));
    }

    @GetMapping("/internship/{internshipId}")
    public ResponseEntity<List<MatchResultDto>> getByInternship(@PathVariable Long internshipId) {
        return ResponseEntity.ok(matchResultService.getByInternship(internshipId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        matchResultService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
