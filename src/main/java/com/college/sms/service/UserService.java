package com.college.sms.service;

import com.college.sms.dto.PageResponse;
import com.college.sms.dto.UpdateUserRequest;
import com.college.sms.dto.UserResponse;

public interface UserService {
    PageResponse<UserResponse> getAllUsers(int page, int size, String sortBy, String direction, String keyword);
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UpdateUserRequest request);
    void deleteUser(Long id);
    UserResponse setEnabled(Long id, boolean enabled);
}
