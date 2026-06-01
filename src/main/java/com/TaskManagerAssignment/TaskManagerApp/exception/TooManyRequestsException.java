package com.TaskManagerAssignment.TaskManagerApp.exception;

public class TooManyRequestsException extends RuntimeException {
    public TooManyRequestsException(String message) {
        super(message);
    }
}