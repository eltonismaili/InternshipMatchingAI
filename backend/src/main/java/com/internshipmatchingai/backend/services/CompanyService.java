package com.internshipmatchingai.backend.services;

import com.internshipmatchingai.backend.dtos.CompanyDto;

import java.util.List;

public interface CompanyService {

    CompanyDto createForUser(Long userId, CompanyDto dto);

    CompanyDto getById(Long id);

    CompanyDto getByUserId(Long userId);

    List<CompanyDto> getAll();

    CompanyDto update(Long id, CompanyDto dto);

    void delete(Long id);
}
