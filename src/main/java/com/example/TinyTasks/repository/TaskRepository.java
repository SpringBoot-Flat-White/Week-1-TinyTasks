package com.example.TinyTasks.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Repository;

import com.example.TinyTasks.model.Task;

/**
 * In-memory repository for Task persistence.
 * Stores tasks in a List and manages ID generation.
 */
@Repository
public class TaskRepository {
    private final List<Task> tasks = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    /**
     * Find all tasks.
     *
     * @return List of all tasks
     */
    public List<Task> findAll() {
        return new ArrayList<>(tasks);
    }

    /**
     * Find a task by ID.
     *
     * @param id the task ID
     * @return Optional containing the task or empty if not found
     */
    public Optional<Task> findById(long id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst();
    }

    /**
     * Save a new task (auto-generates ID).
     *
     * @param title the task title
     * @return the saved Task with auto-generated ID
     */
    public Task save(String title) {
        long newId = idCounter.getAndIncrement();
        Task task = new Task(newId, title);
        tasks.add(task);
        return task;
    }

    /**
     * Update an existing task.
     *
     * @param task the task to update
     * @return true if updated, false if not found
     */
    public boolean update(Task task) {
        return findById(task.getId())
                .map(existing -> {
                    existing.setDone(task.isDone());
                    return true;
                })
                .orElse(false);
    }

    /**
     * Delete a task by ID.
     *
     * @param id the task ID
     * @return true if deleted, false if not found
     */
    public boolean deleteById(long id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    /**
     * Get the current ID counter (for testing).
     *
     * @return the next ID to be assigned
     */
    public long getNextId() {
        return idCounter.get();
    }
}
