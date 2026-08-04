package com.college.sms.service;

import com.college.sms.dto.ChangePasswordRequest;
import com.college.sms.dto.UpdateProfileRequest;
import com.college.sms.dto.UserResponse;

public interface ProfileService {
    UserResponse getProfile(String email);
    UserResponse updateProfile(String email, UpdateProfileRequest request);
    void changePassword(String email, ChangePasswordRequest request);
}
