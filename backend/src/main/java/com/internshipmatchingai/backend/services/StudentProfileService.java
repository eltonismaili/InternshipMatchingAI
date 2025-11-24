package com.internshipmatchingai.backend.services;

import com.internshipmatchingai.backend.dtos.StudentProfileDto;

import java.util.List;

public interface StudentProfileService {

    StudentProfileDto createForUser(Long userId, StudentProfileDto dto);

    StudentProfileDto getById(Long id);

    StudentProfileDto getByUserId(Long userId);

    List<StudentProfileDto> getAll();

    StudentProfileDto update(Long id, StudentProfileDto dto);

    void delete(Long id);
}
