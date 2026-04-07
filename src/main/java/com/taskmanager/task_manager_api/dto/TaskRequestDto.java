package com.taskmanager.task_manager_api.dto;

import jakarta.validation.constraints.NotBlank;

public class TaskRequestDto {

    @NotBlank
    private String title;

    private boolean done;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
