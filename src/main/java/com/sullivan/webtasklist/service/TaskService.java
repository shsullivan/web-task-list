package com.sullivan.webtasklist.service;

import com.sullivan.webtasklist.model.Task;
import com.sullivan.webtasklist.repository.TaskRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class TaskService {

    // Instantiate EntityManagerFactory for use interacting with Repo layer
    private final EntityManagerFactory emf;

    //Constructor
    public TaskService(EntityManagerFactory emf) {
        this.emf = emf;
    }

    /**
     * Adds a task to the database by creating a task from user input then passing that task to the repository layer to
     * then be saved
     * @param description String provided by user describing the task to be added
     */
    public void addTask(String description) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            TaskRepository repository = new TaskRepository(em);
            Task task = new Task(description);
            repository.save(task);
            tx.commit();
        }
        catch (Exception ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
                System.out.println(ex.getMessage());
            }
        }
        finally {
            em.close();
        }
    }

    /**
     * Deletes a task from the database by first passing the id to the Repository layer where the task is located by ID
     * and then deleted using the EntityManagers .remove() method.
     * @param id integer provided by the user corresponding to the tasking needing to be deleted.
     */
    public void deleteTaskById(Integer id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            TaskRepository repository = new TaskRepository(em);
            repository.deleteById(id);
            tx.commit();
            System.out.println("Task " + id + " has been deleted");
        }
        catch (Exception ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
                System.out.println("Failed to delete Task " + id + ": " + ex.getMessage());
            }
        }
        finally {
            em.close();
        }
    }

    /**
     * Calls the repository for a list of all tasks in the database and prints that list to the console
     * @return a List of tasks that can be iterated over by the controller and printed to the console.
     */
    public void findAllTasks() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            TaskRepository repository = new TaskRepository(em);
            List<Task> tasks = repository.findAll();
            tx.commit();
            for (Task task : tasks) {
                System.out.println(task);
            }
        } catch (Exception ex) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
                System.out.println(ex.getMessage());
            }
        } finally {
            em.close();
        }
    }


}
