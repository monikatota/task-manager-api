package com.taskmanager.task_manager_api.controller;

import com.taskmanager.task_manager_api.dto.TaskMapper;
import com.taskmanager.task_manager_api.dto.TaskRequestDto;
import com.taskmanager.task_manager_api.dto.TaskResponseDto;
import com.taskmanager.task_manager_api.model.Task;
import com.taskmanager.task_manager_api.model.User;
import com.taskmanager.task_manager_api.service.TaskService;
import com.taskmanager.task_manager_api.service.UserService;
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
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<User> getUser(@PathVariable Long userId) {
        return userService.getUserById(userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping("/{userId}/tasks")
    public List<Task> getTasksForUser(@PathVariable Long userId) {
        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return user.getTasks();
    }

    @PostMapping("/{userId}/tasks")
    public ResponseEntity<TaskResponseDto> createTaskForUser(
            @PathVariable Long userId,
            @RequestBody TaskRequestDto dto) {

        Task savedTask = taskService.createTaskForUser(userId, TaskMapper.toEntity(dto));
        return ResponseEntity.status(201).body(TaskMapper.toDto(savedTask));
    }
}
