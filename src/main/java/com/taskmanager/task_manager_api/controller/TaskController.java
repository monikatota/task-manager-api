package com.taskmanager.task_manager_api.controller;

import com.taskmanager.task_manager_api.dto.TaskMapper;
import com.taskmanager.task_manager_api.dto.TaskRequestDto;
import com.taskmanager.task_manager_api.dto.TaskResponseDto;
import com.taskmanager.task_manager_api.model.Task;
import com.taskmanager.task_manager_api.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public List<TaskResponseDto> getAllTasks() {
        return taskService.getAllTasks()
                .stream()
                .map(TaskMapper::toDto)
                .toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTask(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(TaskMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(
            @Valid @RequestBody TaskRequestDto dto) {
        Task task = taskService.createTask(TaskMapper.toEntity(dto));
        return ResponseEntity.status(201).body(TaskMapper.toDto(task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        boolean deleted = taskService.deleteTask(id);

        if (deleted) {
            return ResponseEntity.noContent().build(); // 204
        } else {
            return ResponseEntity.notFound().build(); // 404
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(
            @PathVariable Long id,
            @RequestBody @Valid TaskRequestDto dto) {

        return taskService.updateTask(id, TaskMapper.toEntity(dto))
                .map(TaskMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
