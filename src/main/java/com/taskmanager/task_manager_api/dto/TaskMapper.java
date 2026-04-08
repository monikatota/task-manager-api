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
        TaskResponseDto dto = new TaskResponseDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDone(task.isDone());

        if (task.getUser() != null) {
            dto.setUserId(task.getUser().getId());
        }

        return dto;
    }
}
