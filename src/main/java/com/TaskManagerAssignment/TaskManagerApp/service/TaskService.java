package com.TaskManagerAssignment.TaskManagerApp.service;

import com.TaskManagerAssignment.TaskManagerApp.dto.TaskRequest;
import com.TaskManagerAssignment.TaskManagerApp.dto.TaskResponse;
import com.TaskManagerAssignment.TaskManagerApp.entity.AppUser;
import com.TaskManagerAssignment.TaskManagerApp.entity.TaskItem;
import com.TaskManagerAssignment.TaskManagerApp.exception.NotFoundException;
import com.TaskManagerAssignment.TaskManagerApp.repository.TaskRepository;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserService userService;

    public TaskService(TaskRepository taskRepository, UserService userService) {
        this.taskRepository = taskRepository;
        this.userService = userService;
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks(String email) {
        AppUser user = userService.findByEmail(email);
        return taskRepository.findAllByOwnerIdOrderByUpdatedAtDesc(user.getId())
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public TaskResponse createTask(String email, TaskRequest taskRequest) {
        AppUser user = userService.findByEmail(email);
        TaskItem task = TaskItem.builder()
                .title(taskRequest.getTitle().trim())
                .description(normalizeDescription(taskRequest.getDescription()))
                .stage(taskRequest.getStage())
                .owner(user)
                .build();

        return toResponse(taskRepository.save(task));
    }

    public TaskResponse updateTask(String email, UUID taskId, TaskRequest taskRequest) {
        AppUser user = userService.findByEmail(email);
        TaskItem task = taskRepository.findByIdAndOwnerId(taskId, user.getId())
                .orElseThrow(() -> new NotFoundException("Task not found"));

        task.setTitle(taskRequest.getTitle().trim());
        task.setDescription(normalizeDescription(taskRequest.getDescription()));
        task.setStage(taskRequest.getStage());

        return toResponse(taskRepository.save(task));
    }

    public void deleteTask(String email, UUID taskId) {
        AppUser user = userService.findByEmail(email);
        TaskItem task = taskRepository.findByIdAndOwnerId(taskId, user.getId())
                .orElseThrow(() -> new NotFoundException("Task not found"));
        taskRepository.delete(task);
    }

    private TaskResponse toResponse(TaskItem task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .stage(task.getStage())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .userId(task.getOwner().getId())
                .build();
    }

    private String normalizeDescription(String description) {
        if (description == null) {
            return null;
        }
        String trimmed = description.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}