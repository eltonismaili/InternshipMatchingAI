package com.internshipmatchingai.backend.mappers;

import com.internshipmatchingai.backend.dtos.CompanyDto;
import com.internshipmatchingai.backend.entities.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    @Mapping(source = "companyName", target = "name")
    @Mapping(source = "user.email", target = "email")
    CompanyDto toDto(Company company);

    @Mapping(target = "companyName", source = "name")
    @Mapping(target = "user", ignore = true)
    Company toEntity(CompanyDto dto);
}
