package com.taskmanager.task_manager_api.repository;

import com.taskmanager.task_manager_api.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}