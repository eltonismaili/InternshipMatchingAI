package com.internshipmatchingai.backend.services.impl;

import com.internshipmatchingai.backend.dtos.InternshipDto;
import com.internshipmatchingai.backend.entities.Company;
import com.internshipmatchingai.backend.entities.InternshipPosition;
import com.internshipmatchingai.backend.exceptions.ResourceNotFoundException;
import com.internshipmatchingai.backend.mappers.InternshipMapper;
import com.internshipmatchingai.backend.repositories.CompanyRepository;
import com.internshipmatchingai.backend.repositories.InternshipPositionRepository;
import com.internshipmatchingai.backend.services.InternshipPositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InternshipPositionServiceImpl implements InternshipPositionService {

    private final InternshipPositionRepository internshipPositionRepository;
    private final CompanyRepository companyRepository;
    private final InternshipMapper internshipMapper;

    @Override
    public InternshipDto createForCompany(Long companyId, InternshipDto dto) {
        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + companyId));

        InternshipPosition internship = internshipMapper.toEntity(dto);
        internship.setCompany(company);

        // requiredSkills: String -> List<String>
        if (dto.getRequiredSkills() != null) {
            List<String> skills = Arrays.stream(dto.getRequiredSkills().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toList();
            internship.setRequiredSkills(skills);
        }

        internship.setType(InternshipPosition.Type.valueOf(dto.getType()));

        // if you added durationMonths to entity, also set it here:
        // internship.setDurationMonths(dto.getDurationMonths());

        InternshipPosition saved = internshipPositionRepository.save(internship);
        return mapInternshipToDto(saved);
    }


    @Override
    public InternshipDto getById(Long id) {
        InternshipPosition internship = internshipPositionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Internship position not found with id: " + id));
        return mapInternshipToDto(internship);
    }

    @Override
    public List<InternshipDto> getAll() {
        return internshipPositionRepository.findAll()
                .stream()
                .map(this::mapInternshipToDto)
                .toList();
    }

    @Override
    public List<InternshipDto> getByCompany(Long companyId) {
        return internshipPositionRepository.findByCompanyId(companyId)
                .stream()
                .map(this::mapInternshipToDto)
                .toList();
    }

    @Override
    public InternshipDto update(Long id, InternshipDto dto) {
        InternshipPosition existing = internshipPositionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Internship position not found with id: " + id));

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setLocation(dto.getLocation());
        existing.setType(InternshipPosition.Type.valueOf(dto.getType()));

        if (dto.getRequiredSkills() != null) {
            List<String> skills = Arrays.stream(dto.getRequiredSkills().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .toList();
            existing.setRequiredSkills(skills);
        }

        InternshipPosition saved = internshipPositionRepository.save(existing);
        return mapInternshipToDto(saved);
    }

    @Override
    public void delete(Long id) {
        if (!internshipPositionRepository.existsById(id)) {
            throw new ResourceNotFoundException("Internship position not found with id: " + id);
        }
        internshipPositionRepository.deleteById(id);
    }

    private InternshipDto mapInternshipToDto(InternshipPosition internship) {
        InternshipDto dto = internshipMapper.toDto(internship);
        if (internship.getRequiredSkills() != null && !internship.getRequiredSkills().isEmpty()) {
            dto.setRequiredSkills(String.join(", ", internship.getRequiredSkills()));
        }
        return dto;
    }
}
