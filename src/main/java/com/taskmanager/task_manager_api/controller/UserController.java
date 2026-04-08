package com.taskmanager.task_manager_api.controller;

import com.taskmanager.task_manager_api.dto.*;
import com.taskmanager.task_manager_api.model.Task;
import com.taskmanager.task_manager_api.model.User;
import com.taskmanager.task_manager_api.service.TaskService;
import com.taskmanager.task_manager_api.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final TaskService taskService;

    public UserController(UserService userService, TaskService taskService) {
        this.userService = userService;
        this.taskService = taskService;
    }

    @GetMapping
    public List<UserResponseDto> getAllUsers() {
        return userService.getAllUsers()
                .stream()
                .map(UserMapper::toDto)
                .toList();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable Long userId) {
        return userService.getUserById(userId)
                .map(UserMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto dto) {
        User saved = userService.createUser(UserMapper.toEntity(dto));
        return ResponseEntity.status(201).body(UserMapper.toDto(saved));
    }

    @GetMapping("/{userId}/tasks")
    public ResponseEntity<List<TaskResponseDto>> getTasksForUser(@PathVariable Long userId) {
        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        List<TaskResponseDto> tasks = user.getTasks()
                .stream()
                .map(TaskMapper::toDto)
                .toList();
        return ResponseEntity.ok(tasks);
    }

    @PostMapping("/{userId}/tasks")
    public ResponseEntity<TaskResponseDto> createTaskForUser(
            @PathVariable Long userId,
            @Valid @RequestBody TaskRequestDto dto) {

        Task savedTask = taskService.createTaskForUser(userId, TaskMapper.toEntity(dto));
        return ResponseEntity.status(201).body(TaskMapper.toDto(savedTask));
    }
}
