package com.taskmanager.task_manager_api.dto;

public class UserResponseDto {
    private Long id;
    private String username;
    private int tasksNumber;

    public UserResponseDto(Long id, String username, int tasksNumber) {
        this.id = id;
        this.username = username;
        this.tasksNumber = tasksNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getTasksNumber() {
        return tasksNumber;
    }

    public void setTasksNumber(int tasksNumber) {
        this.tasksNumber = tasksNumber;
    }
}
