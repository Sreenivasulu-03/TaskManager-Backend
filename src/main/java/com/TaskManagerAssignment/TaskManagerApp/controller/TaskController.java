package com.TaskManagerAssignment.TaskManagerApp.controller;

import com.TaskManagerAssignment.TaskManagerApp.dto.Response;
import com.TaskManagerAssignment.TaskManagerApp.dto.TaskRequest;
import com.TaskManagerAssignment.TaskManagerApp.dto.TaskResponse;
import com.TaskManagerAssignment.TaskManagerApp.service.TaskService;
import jakarta.validation.Valid;
import java.security.Principal;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    public ResponseEntity<Response<List<TaskResponse>>> getTasks(Principal principal) {
        List<TaskResponse> tasks = taskService.getAllTasks(principal.getName());
        return ResponseEntity.ok(Response.<List<TaskResponse>>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Tasks retrieved successfully")
                .data(tasks)
                .build());
    }

    @PostMapping
    public ResponseEntity<Response<TaskResponse>> createTask(Principal principal, @Valid @RequestBody TaskRequest taskRequest) {
        TaskResponse task = taskService.createTask(principal.getName(), taskRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(Response.<TaskResponse>builder()
                .statusCode(HttpStatus.CREATED.value())
                .message("Task created successfully")
                .data(task)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Response<TaskResponse>> updateTask(
            Principal principal,
            @PathVariable UUID id,
            @Valid @RequestBody TaskRequest taskRequest) {
        TaskResponse task = taskService.updateTask(principal.getName(), id, taskRequest);
        return ResponseEntity.ok(Response.<TaskResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Task updated successfully")
                .data(task)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Response<Void>> deleteTask(Principal principal, @PathVariable UUID id) {
        taskService.deleteTask(principal.getName(), id);
        return ResponseEntity.ok(Response.<Void>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Task deleted successfully")
                .build());
    }
}