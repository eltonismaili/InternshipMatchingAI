package com.internshipmatchingai.backend.services.impl;

import com.internshipmatchingai.backend.dtos.MatchResultDto;
import com.internshipmatchingai.backend.entities.InternshipPosition;
import com.internshipmatchingai.backend.entities.MatchResult;
import com.internshipmatchingai.backend.entities.StudentProfile;
import com.internshipmatchingai.backend.exceptions.ResourceNotFoundException;
import com.internshipmatchingai.backend.mappers.MatchResultMapper;
import com.internshipmatchingai.backend.repositories.InternshipPositionRepository;
import com.internshipmatchingai.backend.repositories.MatchResultRepository;
import com.internshipmatchingai.backend.repositories.StudentProfileRepository;
import com.internshipmatchingai.backend.services.MatchResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatchResultServiceImpl implements MatchResultService {

    private final MatchResultRepository matchResultRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final InternshipPositionRepository internshipPositionRepository;
    private final MatchResultMapper matchResultMapper;

    @Override
    public MatchResultDto create(MatchResultDto dto) {
        MatchResult match = matchResultMapper.toEntity(dto);

        StudentProfile student = studentProfileRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student profile not found with id: " + dto.getStudentId()));
        InternshipPosition internship = internshipPositionRepository.findById(dto.getInternshipId())
                .orElseThrow(() -> new ResourceNotFoundException("Internship not found with id: " + dto.getInternshipId()));

        match.setStudent(student);
        match.setInternship(internship);

        MatchResult saved = matchResultRepository.save(match);
        return matchResultMapper.toDTO(saved);
    }

    @Override
    public List<MatchResultDto> getByStudent(Long studentId) {
        return matchResultRepository.findByStudentId(studentId)
                .stream()
                .map(matchResultMapper::toDTO)
                .toList();
    }

    @Override
    public List<MatchResultDto> getByInternship(Long internshipId) {
        return matchResultRepository.findByInternshipId(internshipId)
                .stream()
                .map(matchResultMapper::toDTO)
                .toList();
    }

    @Override
    public void delete(Long id) {
        if (!matchResultRepository.existsById(id)) {
            throw new ResourceNotFoundException("Match result not found with id: " + id);
        }
        matchResultRepository.deleteById(id);
    }
}
