package com.TaskManagerAssignment.TaskManagerApp.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserRequest {

    @NotBlank(message = "username required")
    private String username;

    @Size(min = 6)
    @NotBlank(message = "password required")
    private String password;
}
