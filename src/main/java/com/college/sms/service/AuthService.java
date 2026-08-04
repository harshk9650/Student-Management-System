package com.college.sms.service;

import com.college.sms.dto.JwtResponse;
import com.college.sms.dto.LoginRequest;
import com.college.sms.dto.RegisterRequest;
import com.college.sms.dto.UserResponse;

public interface AuthService {
    UserResponse register(RegisterRequest request);
    JwtResponse login(LoginRequest request);
}
