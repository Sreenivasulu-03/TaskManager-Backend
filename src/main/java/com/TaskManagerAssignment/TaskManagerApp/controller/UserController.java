package com.TaskManagerAssignment.TaskManagerApp.controller;

import com.TaskManagerAssignment.TaskManagerApp.dto.AuthResponse;
import com.TaskManagerAssignment.TaskManagerApp.dto.LoginRequest;
import com.TaskManagerAssignment.TaskManagerApp.dto.RegisterRequest;
import com.TaskManagerAssignment.TaskManagerApp.dto.Response;
import com.TaskManagerAssignment.TaskManagerApp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<Response<AuthResponse>> signUp(@Valid @RequestBody RegisterRequest registerRequest){
        AuthResponse authResponse = userService.register(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(Response.<AuthResponse>builder()
                .statusCode(HttpStatus.CREATED.value())
                .message("User registered successfully")
                .data(authResponse)
                .build());
    }

    @PostMapping("/login")
    public ResponseEntity<Response<AuthResponse>> login(@Valid @RequestBody LoginRequest loginRequest){
        AuthResponse authResponse = userService.login(loginRequest);
        return ResponseEntity.ok(Response.<AuthResponse>builder()
                .statusCode(HttpStatus.OK.value())
                .message("Login successful")
                .data(authResponse)
                .build());
    }


}
