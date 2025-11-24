package com.internshipmatchingai.backend.services;

import com.internshipmatchingai.backend.dtos.MatchResultDto;

import java.util.List;

public interface MatchResultService {

    MatchResultDto create(MatchResultDto dto);

    List<MatchResultDto> getByStudent(Long studentId);

    List<MatchResultDto> getByInternship(Long internshipId);

    void delete(Long id);
}
