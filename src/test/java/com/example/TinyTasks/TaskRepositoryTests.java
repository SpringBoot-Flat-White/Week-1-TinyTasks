package com.example.TinyTasks;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.example.TinyTasks.model.Task;
import com.example.TinyTasks.repository.TaskRepository;

/**
 * Unit tests for TaskRepository.
 * Tests CRUD operations and ID generation.
 */
@DisplayName("TaskRepository Tests")
public class TaskRepositoryTests {
    private TaskRepository repository;

    @BeforeEach
    void setUp() {
        repository = new TaskRepository();
    }

    @Test
    @DisplayName("Should generate unique sequential IDs")
    void testIdGeneration() {
        Task task1 = repository.save("First task");
        Task task2 = repository.save("Second task");

        assertEquals(1, task1.getId());
        assertEquals(2, task2.getId());
        assertEquals(3, repository.getNextId());
    }

    @Test
    @DisplayName("Should find task by existing ID")
    void testFindByIdExists() {
        Task saved = repository.save("Test task");
        Optional<Task> found = repository.findById(saved.getId());

        assertTrue(found.isPresent());
        assertEquals("Test task", found.get().getTitle());
    }

    @Test
    @DisplayName("Should return empty Optional for non-existent ID")
    void testFindByIdNotFound() {
        Optional<Task> found = repository.findById(999);
        assertTrue(found.isEmpty());
    }

    @Test
    @DisplayName("Should find all tasks")
    void testFindAll() {
        repository.save("Task 1");
        repository.save("Task 2");
        repository.save("Task 3");

        assertEquals(3, repository.findAll().size());
    }

    @Test
    @DisplayName("Should delete task by ID")
    void testDeleteById() {
        Task task = repository.save("To delete");
        boolean deleted = repository.deleteById(task.getId());

        assertTrue(deleted);
        assertTrue(repository.findById(task.getId()).isEmpty());
    }

    @Test
    @DisplayName("Should return false when deleting non-existent task")
    void testDeleteByIdNotFound() {
        boolean deleted = repository.deleteById(999);
        assertFalse(deleted);
    }

    @Test
    @DisplayName("Should update task completion status")
    void testUpdate() {
        Task task = repository.save("Task to update");
        task.setDone(true);

        boolean updated = repository.update(task);

        assertTrue(updated);
        assertTrue(repository.findById(task.getId()).get().isDone());
    }
}
