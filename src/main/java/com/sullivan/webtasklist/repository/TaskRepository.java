package com.sullivan.webtasklist.repository;

import com.sullivan.webtasklist.model.Task;
import jakarta.persistence.EntityManager;

import java.util.List;

public class TaskRepository {

    // Attributes
    private final EntityManager em;

    // Constructor
    public TaskRepository(EntityManager em) {
        this.em = em;
    }

    public void save(Task task) {
        em.persist(task);
    }

    public void deleteById(int id) {
        Task ref = em.getReference(Task.class, id);
        em.remove(ref);
    }

    public List<Task> findAll() {
        return em.createQuery("SELECT t FROM Task t", Task.class).getResultList();
    }

}
