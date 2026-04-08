package com.taskmanager.task_manager_api.dto;

public class TaskResponseDto {

    private Long id;
    private String title;
    private boolean done;
    private Long userId;

    public TaskResponseDto() {

    }

    public TaskResponseDto(Long id, String title, boolean done) {
        this.id = id;
        this.title = title;
        this.done = done;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public boolean isDone() {
        return done;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
