package com.taskmanager.task_manager_api;

import com.taskmanager.task_manager_api.model.Task;
import com.taskmanager.task_manager_api.repository.TaskRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class TaskManagerApiApplication{
    @Bean
    CommandLineRunner run(TaskRepository taskRepository) {
        return args -> {
            Task task = new Task();
            task.setTitle("my first task juhuuu");
            task.setDone(false);

            taskRepository.save(task);
        };
    }

	public static void main(String[] args) {
		SpringApplication.run(TaskManagerApiApplication.class, args);
	}
}
