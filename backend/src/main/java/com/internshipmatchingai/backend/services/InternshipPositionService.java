package com.internshipmatchingai.backend.services;

import com.internshipmatchingai.backend.dtos.InternshipDto;

import java.util.List;

public interface InternshipPositionService {

    InternshipDto createForCompany(Long companyId, InternshipDto dto);

    InternshipDto getById(Long id);

    List<InternshipDto> getAll();

    List<InternshipDto> getByCompany(Long companyId);

    InternshipDto update(Long id, InternshipDto dto);

    void delete(Long id);
}
