package com.insurance.customer.controller;

import com.insurance.customer.dto.request.LoginRequest;
import com.insurance.customer.dto.request.RegisterRequest;
import com.insurance.customer.dto.response.ApiResponse;
import com.insurance.customer.dto.response.LoginResponse;
import com.insurance.customer.dto.response.RegisterResponse;
import com.insurance.customer.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<RegisterResponse>> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response = authService.register(request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        200,
                        true,
                        "Login Successful",
                        response
                )
        );
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginRequest request) {

        LoginResponse response = authService.login(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                201,
                                true,
                                "Customer registered successfully",
                                response
                        )
                );
    }

}