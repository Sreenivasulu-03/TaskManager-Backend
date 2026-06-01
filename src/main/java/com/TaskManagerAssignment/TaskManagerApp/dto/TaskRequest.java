package com.TaskManagerAssignment.TaskManagerApp.dto;

import com.TaskManagerAssignment.TaskManagerApp.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TaskRequest {

	@NotBlank(message = "title is required")
	@Size(max = 120, message = "title must be at most 120 characters")
	private String title;

	@Size(max = 5000, message = "description must be at most 5000 characters")
	private String description;

	@NotNull(message = "stage is required")
	private Status stage;
}
