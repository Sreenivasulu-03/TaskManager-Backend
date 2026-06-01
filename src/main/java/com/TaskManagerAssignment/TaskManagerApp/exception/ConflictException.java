package com.TaskManagerAssignment.TaskManagerApp.exception;

public class ConflictException extends RuntimeException {
    public ConflictException(String message) {
        super(message);
    }
}