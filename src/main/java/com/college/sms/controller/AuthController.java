package com.college.sms.controller;

import com.college.sms.dto.ApiResponse;
import com.college.sms.dto.JwtResponse;
import com.college.sms.dto.LoginRequest;
import com.college.sms.dto.RegisterRequest;
import com.college.sms.dto.UserResponse;
import com.college.sms.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Public authentication endpoints: register, login, logout.
 * All other endpoints require a valid JWT issued from /api/auth/login.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse response = authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Account created successfully. Please log in.", response));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<JwtResponse>> login(@Valid @RequestBody LoginRequest request) {
        JwtResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.success("Login successful", response));
    }

    /**
     * JWTs are stateless, so "logout" has nothing to invalidate server-side.
     * This endpoint exists for a clean client contract - the frontend calls it
     * and then discards the token from local storage.
     */
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout() {
        return ResponseEntity.ok(ApiResponse.success("Logged out successfully. Please discard your token.", null));
    }
}
