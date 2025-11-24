package com.internshipmatchingai.backend.services.impl;

import com.internshipmatchingai.backend.dtos.ApplicationDto;
import com.internshipmatchingai.backend.entities.Application;
import com.internshipmatchingai.backend.entities.InternshipPosition;
import com.internshipmatchingai.backend.entities.StudentProfile;
import com.internshipmatchingai.backend.exceptions.ResourceNotFoundException;
import com.internshipmatchingai.backend.mappers.ApplicationMapper;
import com.internshipmatchingai.backend.repositories.ApplicationRepository;
import com.internshipmatchingai.backend.repositories.InternshipPositionRepository;
import com.internshipmatchingai.backend.repositories.StudentProfileRepository;
import com.internshipmatchingai.backend.services.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final InternshipPositionRepository internshipPositionRepository;
    private final ApplicationMapper applicationMapper;

    @Override
    public ApplicationDto create(ApplicationDto dto) {
        Application application = applicationMapper.toEntity(dto);

        StudentProfile student = studentProfileRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student profile not found with id: " + dto.getStudentId()));

        InternshipPosition internship = internshipPositionRepository.findById(dto.getInternshipId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Internship not found with id: " + dto.getInternshipId()));

        application.setStudent(student);
        application.setInternship(internship);
        application.setStatus(Application.Status.valueOf(dto.getStatus()));

        Application saved = applicationRepository.save(application);
        return applicationMapper.toDto(saved);
    }

    @Override
    public ApplicationDto getById(Long id) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + id));
        return applicationMapper.toDto(application);
    }

    @Override
    public List<ApplicationDto> getByStudent(Long studentId) {
        return applicationRepository.findByStudentId(studentId)
                .stream()
                .map(applicationMapper::toDto)
                .toList();
    }

    @Override
    public List<ApplicationDto> getByInternship(Long internshipId) {
        return applicationRepository.findByInternshipId(internshipId)
                .stream()
                .map(applicationMapper::toDto)
                .toList();
    }

    @Override
    public ApplicationDto updateStatus(Long id, String status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with id: " + id));

        application.setStatus(Application.Status.valueOf(status));
        Application saved = applicationRepository.save(application);
        return applicationMapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        if (!applicationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Application not found with id: " + id);
        }
        applicationRepository.deleteById(id);
    }
}
