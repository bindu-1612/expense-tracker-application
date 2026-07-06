package com.bindu.expensetracker.controller;


import com.bindu.expensetracker.dto.*;
import com.bindu.expensetracker.entity.User;
import com.bindu.expensetracker.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Authentication", description = "Authentication APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    @Operation(summary = "Register a new user")
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Object>> registerUser(
            @Valid @RequestBody RegisterRequest request) {

        userService.registerUser(request);

        ApiResponse<Object> response =
                new ApiResponse<>(
                        true,
                        "User registered successfully",
                        null
                );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(summary = "Login and receive JWT token")
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> loginUser(@Valid @RequestBody LoginRequest request) {

        LoginResponse loginResponse = userService.loginUser(request);

        return ResponseEntity.ok(

                new ApiResponse<>(
                        true,
                        "Login successful",
                        loginResponse
                )

        );
    }
}
