package com.internshipmatchingai.backend.controllers;

import com.internshipmatchingai.backend.dtos.StudentProfileDto;
import com.internshipmatchingai.backend.services.StudentProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/student-profiles")
@RequiredArgsConstructor
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    @PostMapping("/user/{userId}")
    public ResponseEntity<StudentProfileDto> createForUser(@PathVariable Long userId,
                                                           @Valid @RequestBody StudentProfileDto dto) {
        return ResponseEntity.ok(studentProfileService.createForUser(userId, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentProfileDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(studentProfileService.getById(id));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<StudentProfileDto> getByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(studentProfileService.getByUserId(userId));
    }

    @GetMapping
    public ResponseEntity<List<StudentProfileDto>> getAll() {
        return ResponseEntity.ok(studentProfileService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentProfileDto> update(@PathVariable Long id,
                                                    @Valid @RequestBody StudentProfileDto dto) {
        return ResponseEntity.ok(studentProfileService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentProfileService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
