package com.internshipmatchingai.backend.services;

import com.internshipmatchingai.backend.dtos.ApplicationDto;

import java.util.List;

public interface ApplicationService {

    ApplicationDto create(ApplicationDto dto);

    ApplicationDto getById(Long id);

    List<ApplicationDto> getByStudent(Long studentId);

    List<ApplicationDto> getByInternship(Long internshipId);

    ApplicationDto updateStatus(Long id, String status); // PENDING / ACCEPTED / REJECTED

    void delete(Long id);
}
