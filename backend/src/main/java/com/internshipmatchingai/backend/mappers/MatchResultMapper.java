package com.internshipmatchingai.backend.mappers;

import com.internshipmatchingai.backend.dtos.MatchResultDto;
import com.internshipmatchingai.backend.entities.MatchResult;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MatchResultMapper {

    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "internship.id", target = "internshipId")
    @Mapping(target = "createdAt", ignore = true)
    MatchResultDto toDTO(MatchResult match);

    @Mapping(target = "student", ignore = true)
    @Mapping(target = "internship", ignore = true)
    MatchResult toEntity(MatchResultDto dto);
}
