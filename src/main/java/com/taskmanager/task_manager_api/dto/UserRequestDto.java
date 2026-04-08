package com.taskmanager.task_manager_api.dto;

import jakarta.validation.constraints.NotBlank;

public class UserRequestDto {
    @NotBlank
    private String username;

    public UserRequestDto(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
