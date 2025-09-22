package com.sullivan.webtasklist.model;

import jakarta.persistence.*;

@Entity
@Table(name = "task", schema = "tasklist")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "taskID", nullable = false)
    private Integer id;

    @Column(name = "description", length = 200)
    private String description;

    // No-Arg Constructor
    protected Task() {}

    // Convenience constructor used in application execution
    public Task(String description) {
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Task " + id +  ": " + description;
    }
}