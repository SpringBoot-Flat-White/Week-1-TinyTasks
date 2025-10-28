package com.example.TinyTasks;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.TinyTasks.controller.TaskController;
import com.example.TinyTasks.model.Task;
import com.example.TinyTasks.repository.TaskRepository;
import com.example.TinyTasks.service.TaskService;

/**
 * Unit tests for TaskController.
 * Tests endpoint logic and error handling.
 */
@DisplayName("TaskController Tests")
public class TaskControllerTests {
    private TaskController taskController;
    private TaskService taskService;

    @BeforeEach
    void setUp() {
        TaskRepository repository = new TaskRepository();
        taskService = new TaskService(repository);
        taskController = new TaskController(taskService);
    }

    @Test
    @DisplayName("Should return 200 with all tasks")
    void testGetAllTasks() {
        taskService.createTask("Task 1");
        taskService.createTask("Task 2");

        ResponseEntity<?> response = taskController.getAllTasks();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof java.util.List);
    }

    @Test
    @DisplayName("Should create task and return 201")
    void testCreateTaskSuccess() {
        Map<String, String> request = Map.of("title", "New task");

        ResponseEntity<?> response = taskController.createTask(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertTrue(response.getBody() instanceof Task);
    }

    @Test
    @DisplayName("Should return 400 for invalid title")
    void testCreateTaskInvalidTitle() {
        Map<String, String> request = Map.of("title", "ab");

        ResponseEntity<?> response = taskController.createTask(request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("Should toggle task and return 200")
    void testToggleTaskSuccess() {
        Task created = taskService.createTask("Test task");

        ResponseEntity<?> response = taskController.toggleTask(created.getId());

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody() instanceof Task);
    }

    @Test
    @DisplayName("Should return 404 for toggle non-existent task")
    void testToggleTaskNotFound() {
        ResponseEntity<?> response = taskController.toggleTask(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    @DisplayName("Should delete task and return 200")
    void testDeleteTaskSuccess() {
        Task created = taskService.createTask("Task to delete");

        ResponseEntity<?> response = taskController.deleteTask(created.getId());

        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    @DisplayName("Should return 404 for delete non-existent task")
    void testDeleteTaskNotFound() {
        ResponseEntity<?> response = taskController.deleteTask(999);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
