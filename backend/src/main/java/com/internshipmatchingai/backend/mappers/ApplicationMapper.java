package com.internshipmatchingai.backend.mappers;

import com.internshipmatchingai.backend.dtos.ApplicationDto;
import com.internshipmatchingai.backend.entities.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {

    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "internship.id", target = "internshipId")
    ApplicationDto toDto(Application application);

    @Mapping(target = "student", ignore = true)      // set in service
    @Mapping(target = "internship", ignore = true)   // set in service
    Application toEntity(ApplicationDto dto);
}
