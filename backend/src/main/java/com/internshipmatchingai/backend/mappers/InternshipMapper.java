package com.internshipmatchingai.backend.mappers;

import com.internshipmatchingai.backend.dtos.InternshipDto;
import com.internshipmatchingai.backend.entities.InternshipPosition;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InternshipMapper {

    @Mapping(source = "company.id", target = "companyId")
    @Mapping(target = "requiredSkills", ignore = true)
    @Mapping(target = "type", ignore = true)
    InternshipDto toDto(InternshipPosition internship);

    @Mapping(target = "company", ignore = true)
    @Mapping(target = "requiredSkills", ignore = true)
    @Mapping(target = "type", ignore = true)
    InternshipPosition toEntity(InternshipDto dto);
}

