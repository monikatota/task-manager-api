package com.taskmanager.task_manager_api.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    // one user has many tasks
    /* mappedBy = "user" — this is the key part.
    It tells Hibernate: you are not managing this relationship,
    it is managed by the user field in the Task class.
    In other words — don't create any extra table or column on the users side,
    the foreign key lives in the tasks table. */
    /* cascade = CascadeType.ALL — all operations on a user (save, delete)
    are automatically applied to their tasks as well. Delete a user → their tasks get deleted too. */
    /* When you remove mappedBy, Hibernate thinks this is a unidirectional relationship
    and has no idea that Task already has a user_id column.
    So it creates an extra join table automatically */
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<Task> tasks = new ArrayList<>();;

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

    public List<Task> getTasks() {
        return tasks;
    }

    public void setTasks(List<Task> tasks) {
        this.tasks = tasks;
    }
}
