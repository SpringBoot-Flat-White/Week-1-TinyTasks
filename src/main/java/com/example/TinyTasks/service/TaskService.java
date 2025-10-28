package com.example.TinyTasks.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.TinyTasks.model.Task;
import com.example.TinyTasks.repository.TaskRepository;

/**
 * Service layer handling business logic and validation for tasks.
 * Delegates persistence to TaskRepository.
 */
@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Get all tasks.
     *
     * @return List of all tasks
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Get a task by ID.
     *
     * @param id the task ID
     * @return Optional containing the task or empty if not found
     */
    public Optional<Task> getTaskById(long id) {
        return taskRepository.findById(id);
    }

    /**
     * Create a new task with validation.
     *
     * @param title the task title
     * @return the created Task
     * @throws IllegalArgumentException if title is null, empty, or less than 3 characters
     */
    public Task createTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title is required");
        }
        if (title.trim().length() < 3) {
            throw new IllegalArgumentException("Title must be at least 3 characters long");
        }
        return taskRepository.save(title.trim());
    }

    /**
     * Toggle the completion status of a task.
     *
     * @param id the task ID
     * @return the updated Task
     * @throws IllegalArgumentException if task is not found
     */
    public Task toggleTask(long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task not found"));
        task.setDone(!task.isDone());
        taskRepository.update(task);
        return task;
    }

    /**
     * Delete a task by ID.
     *
     * @param id the task ID
     * @return true if deleted, false if not found
     */
    public boolean deleteTask(long id) {
        return taskRepository.deleteById(id);
    }
}
