package com.internshipmatchingai.backend.mappers;

import com.internshipmatchingai.backend.dtos.StudentProfileDto;
import com.internshipmatchingai.backend.entities.StudentProfile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentProfileMapper {

    @Mapping(source = "user.id", target = "userId")
    StudentProfileDto toDTO(StudentProfile profile);

    @Mapping(target = "user", ignore = true)
    StudentProfile toEntity(StudentProfileDto dto);
}
