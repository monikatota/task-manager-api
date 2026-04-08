package com.taskmanager.task_manager_api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private boolean done;

    /* Whichever side has @JoinColumn — that side owns the relationship. This is where the user_id foreign key column
    gets created in the database. That's exactly why User has mappedBy — it points back here. */
    /* fetch = FetchType.LAZY — the user is not loaded from the database immediately when you fetch a task.
    It gets loaded only when you actually call task.getUser(). Without this, Hibernate would load the user eagerly
    every time you fetch a task (EAGER is the default for @ManyToOne), which hurts performance with large datasets.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
