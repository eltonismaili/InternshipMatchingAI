package com.internshipmatchingai.backend.services.impl;

import com.internshipmatchingai.backend.dtos.CompanyDto;
import com.internshipmatchingai.backend.entities.Company;
import com.internshipmatchingai.backend.entities.User;
import com.internshipmatchingai.backend.exceptions.ResourceNotFoundException;
import com.internshipmatchingai.backend.mappers.CompanyMapper;
import com.internshipmatchingai.backend.repositories.CompanyRepository;
import com.internshipmatchingai.backend.repositories.UserRepository;
import com.internshipmatchingai.backend.services.CompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final CompanyMapper companyMapper;

    @Override
    public CompanyDto createForUser(Long userId, CompanyDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));

        Company company = companyMapper.toEntity(dto);
        company.setUser(user);

        Company saved = companyRepository.save(company);
        return companyMapper.toDto(saved);
    }

    @Override
    public CompanyDto update(Long id, CompanyDto dto) {
        Company existing = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));

        existing.setCompanyName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setLocation(dto.getLocation());
        existing.setIndustry(dto.getIndustry());

        Company saved = companyRepository.save(existing);
        return companyMapper.toDto(saved);
    }


    @Override
    public CompanyDto getById(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        return companyMapper.toDto(company);
    }

    @Override
    public CompanyDto getByUserId(Long userId) {
        Company company = companyRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found for user id: " + userId));
        return companyMapper.toDto(company);
    }

    @Override
    public List<CompanyDto> getAll() {
        return companyRepository.findAll()
                .stream()
                .map(companyMapper::toDto)
                .toList();
    }


    @Override
    public void delete(Long id) {
        if (!companyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Company not found with id: " + id);
        }
        companyRepository.deleteById(id);
    }
}
