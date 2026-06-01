package com.TaskManagerAssignment.TaskManagerApp.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}