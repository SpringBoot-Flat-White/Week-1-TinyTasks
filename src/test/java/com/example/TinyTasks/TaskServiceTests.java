package com.example.TinyTasks;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.example.TinyTasks.model.Task;
import com.example.TinyTasks.repository.TaskRepository;
import com.example.TinyTasks.service.TaskService;

/**
 * Unit tests for TaskService.
 * Tests validation and business logic.
 */
@DisplayName("TaskService Tests")
public class TaskServiceTests {
    private TaskService taskService;
    private TaskRepository taskRepository;

    @BeforeEach
    void setUp() {
        taskRepository = new TaskRepository();
        taskService = new TaskService(taskRepository);
    }

    @Test
    @DisplayName("Should create task with valid title")
    void testCreateTaskSuccess() {
        Task task = taskService.createTask("Learn Spring Boot");

        assertNotNull(task);
        assertEquals("Learn Spring Boot", task.getTitle());
        assertFalse(task.isDone());
    }

    @Test
    @DisplayName("Should throw exception when title is null")
    void testCreateTaskNullTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask(null);
        });
    }

    @Test
    @DisplayName("Should throw exception when title is empty")
    void testCreateTaskEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask("");
        });
    }

    @Test
    @DisplayName("Should throw exception when title is less than 3 characters")
    void testCreateTaskTooShortTitle() {
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask("ab");
        });
    }

    @Test
    @DisplayName("Should trim whitespace from title")
    void testCreateTaskTrimsWhitespace() {
        Task task = taskService.createTask("  Test task  ");

        assertEquals("Test task", task.getTitle());
    }

    @Test
    @DisplayName("Should toggle task from false to true")
    void testToggleTaskToTrue() {
        Task created = taskService.createTask("Test task");
        Task toggled = taskService.toggleTask(created.getId());

        assertTrue(toggled.isDone());
    }

    @Test
    @DisplayName("Should toggle task from true to false")
    void testToggleTaskToFalse() {
        Task created = taskService.createTask("Test task");
        taskService.toggleTask(created.getId());
        Task toggled = taskService.toggleTask(created.getId());

        assertFalse(toggled.isDone());
    }

    @Test
    @DisplayName("Should throw exception when toggling non-existent task")
    void testToggleTaskNotFound() {
        assertThrows(IllegalArgumentException.class, () -> {
            taskService.toggleTask(999);
        });
    }

    @Test
    @DisplayName("Should delete existing task")
    void testDeleteTaskSuccess() {
        Task created = taskService.createTask("Task to delete");
        boolean deleted = taskService.deleteTask(created.getId());

        assertTrue(deleted);
    }

    @Test
    @DisplayName("Should return false when deleting non-existent task")
    void testDeleteTaskNotFound() {
        boolean deleted = taskService.deleteTask(999);

        assertFalse(deleted);
    }

    @Test
    @DisplayName("Should get all tasks")
    void testGetAllTasks() {
        taskService.createTask("Task 1");
        taskService.createTask("Task 2");
        taskService.createTask("Task 3");

        assertEquals(3, taskService.getAllTasks().size());
    }

    @Test
    @DisplayName("Should get task by ID")
    void testGetTaskById() {
        Task created = taskService.createTask("Test task");
        Task retrieved = taskService.getTaskById(created.getId()).orElse(null);

        assertNotNull(retrieved);
        assertEquals(created.getId(), retrieved.getId());
        assertEquals("Test task", retrieved.getTitle());
    }
}
