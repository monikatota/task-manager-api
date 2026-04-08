package com.taskmanager.task_manager_api.dto;

import com.taskmanager.task_manager_api.model.User;
import jakarta.validation.Valid;

public class UserMapper {

    public static UserResponseDto toDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getTasks() != null ? user.getTasks().size() : 0
        );
    }

    public static User toEntity(@Valid UserRequestDto dto) {
        User user = new User();
        user.setUsername(dto.getUsername());
        return user;
    }
}
