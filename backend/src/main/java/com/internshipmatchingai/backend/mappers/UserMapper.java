package com.internshipmatchingai.backend.mappers;

import com.internshipmatchingai.backend.dtos.UserDto;
import com.internshipmatchingai.backend.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "role", expression = "java(user.getRole().name())")
    @Mapping(target = "skills", ignore = true)
    @Mapping(target = "experienceYears", ignore = true)
    UserDto toDto(User user);

    @Mapping(
            target = "role",
            expression = "java(com.internshipmatchingai.backend.entities.User.Role.valueOf(dto.getRole()))"
    )
    User toEntity(UserDto dto);
}
