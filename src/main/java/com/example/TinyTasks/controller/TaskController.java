package com.example.TinyTasks.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TinyTasks.model.ErrorResponse;
import com.example.TinyTasks.model.Task;
import com.example.TinyTasks.service.TaskService;

/**
 * REST Controller for Task management.
 * Exposes CRUD-like endpoints for the frontend.
 */
@RestController
@RequestMapping("/api/todos")
@CrossOrigin(origins = "http://localhost:5500")
public class TaskController {
    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * GET /api/todos - List all tasks.
     */
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    /**
     * POST /api/todos - Create a new task.
     *
     * @param request JSON body with "title" field
     * @return created Task or error response
     */
    @PostMapping
    public ResponseEntity<?> createTask(@RequestBody Map<String, String> request) {
        try {
            String title = request.get("title");
            Task task = taskService.createTask(title);
            return ResponseEntity.status(HttpStatus.CREATED).body(task);
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    /**
     * PUT /api/todos/{id}/toggle - Toggle task completion status.
     *
     * @param id the task ID
     * @return updated Task or error response
     */
    @PutMapping("/{id}/toggle")
    public ResponseEntity<?> toggleTask(@PathVariable long id) {
        try {
            Task task = taskService.toggleTask(id);
            return ResponseEntity.ok(task);
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse(e.getMessage()));
        }
    }

    /**
     * DELETE /api/todos/{id} - Delete a task by ID.
     *
     * @param id the task ID
     * @return success response or error
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable long id) {
        boolean deleted = taskService.deleteTask(id);
        if (deleted) {
            return ResponseEntity.ok(Map.of("message", "Task deleted successfully"));
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new ErrorResponse("Not found"));
        }
    }
}
