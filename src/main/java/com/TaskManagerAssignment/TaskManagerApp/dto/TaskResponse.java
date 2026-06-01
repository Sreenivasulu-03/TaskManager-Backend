package com.TaskManagerAssignment.TaskManagerApp.dto;

import com.TaskManagerAssignment.TaskManagerApp.enums.Status;
import java.time.Instant;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskResponse {
    private UUID id;
    private String title;
    private String description;
    private Status stage;
    private Instant createdAt;
    private Instant updatedAt;
    private UUID userId;
}