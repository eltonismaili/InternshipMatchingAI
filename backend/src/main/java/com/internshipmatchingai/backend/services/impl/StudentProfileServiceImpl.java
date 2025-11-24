package com.internshipmatchingai.backend.services.impl;

import com.internshipmatchingai.backend.dtos.StudentProfileDto;
import com.internshipmatchingai.backend.entities.StudentProfile;
import com.internshipmatchingai.backend.entities.User;
import com.internshipmatchingai.backend.exceptions.ResourceNotFoundException;
import com.internshipmatchingai.backend.mappers.StudentProfileMapper;
import com.internshipmatchingai.backend.repositories.StudentProfileRepository;
import com.internshipmatchingai.backend.repositories.UserRepository;
import com.internshipmatchingai.backend.services.StudentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentProfileRepository studentProfileRepository;
    private final UserRepository userRepository;
    private final StudentProfileMapper studentProfileMapper;

    @Override
    public StudentProfileDto createForUser(Long userId, StudentProfileDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        StudentProfile profile = studentProfileMapper.toEntity(dto);
        profile.setUser(user);

        StudentProfile saved = studentProfileRepository.save(profile);
        return studentProfileMapper.toDTO(saved);
    }

    @Override
    public StudentProfileDto getById(Long id) {
        StudentProfile profile = studentProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found with id: " + id));
        return studentProfileMapper.toDTO(profile);
    }

    @Override
    public StudentProfileDto getByUserId(Long userId) {
        StudentProfile profile = studentProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found for user id: " + userId));
        return studentProfileMapper.toDTO(profile);
    }

    @Override
    public List<StudentProfileDto> getAll() {
        return studentProfileRepository.findAll()
                .stream()
                .map(studentProfileMapper::toDTO)
                .toList();
    }

    @Override
    public StudentProfileDto update(Long id, StudentProfileDto dto) {
        StudentProfile existing = studentProfileRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found with id: " + id));

        existing.setUniversity(dto.getUniversity());
        existing.setFieldOfStudy(dto.getFieldOfStudy());
        existing.setYear(dto.getYear());
        existing.setSkills(dto.getSkills());
        existing.setBio(dto.getBio());
        existing.setCvFilePath(dto.getCvFilePath());

        StudentProfile saved = studentProfileRepository.save(existing);
        return studentProfileMapper.toDTO(saved);
    }

    @Override
    public void delete(Long id) {
        if (!studentProfileRepository.existsById(id)) {
            throw new ResourceNotFoundException("Student profile not found with id: " + id);
        }
        studentProfileRepository.deleteById(id);
    }
}
