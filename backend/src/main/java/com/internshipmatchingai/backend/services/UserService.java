package com.internshipmatchingai.backend.services;

import com.internshipmatchingai.backend.dtos.UserDto;

import java.util.List;

public interface UserService {

    UserDto create(UserDto dto);

    UserDto getById(Long id);

    UserDto getByEmail(String email);

    List<UserDto> getAll();

    UserDto update(Long id, UserDto dto);

    void delete(Long id);

    boolean existsByEmail(String email);
}
