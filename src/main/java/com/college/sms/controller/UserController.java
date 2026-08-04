package com.college.sms.controller;

import com.college.sms.dto.ApiResponse;
import com.college.sms.dto.PageResponse;
import com.college.sms.dto.UpdateUserRequest;
import com.college.sms.dto.UserResponse;
import com.college.sms.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Admin-only user management. Access to all endpoints here is restricted to
 * ROLE_ADMIN by SecurityConfig (/api/users/** -> hasRole("ADMIN")).
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<UserResponse>>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String keyword) {
        PageResponse<UserResponse> result = userService.getAllUsers(page, size, sortBy, direction, keyword);
        return ResponseEntity.ok(ApiResponse.success("Users fetched successfully", result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("User fetched successfully", userService.getUserById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(@PathVariable Long id,
                                                                  @Valid @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success("User updated successfully", userService.updateUser(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }

    @PatchMapping("/{id}/enable")
    public ResponseEntity<ApiResponse<UserResponse>> enableUser(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("User enabled successfully", userService.setEnabled(id, true)));
    }

    @PatchMapping("/{id}/disable")
    public ResponseEntity<ApiResponse<UserResponse>> disableUser(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.success("User disabled successfully", userService.setEnabled(id, false)));
    }
}
