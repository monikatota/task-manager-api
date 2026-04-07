package com.taskmanager.task_manager_api.dto;

import com.taskmanager.task_manager_api.model.Task;

public class TaskMapper {
    public static Task toEntity(TaskRequestDto dto) {
        Task task = new Task();
        task.setTitle(dto.getTitle());
        task.setDone(dto.isDone());
        return task;
    }

    public static TaskResponseDto toDto(Task task) {
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.isDone()
        );
    }
}
