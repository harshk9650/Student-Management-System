package com.college.sms.service.impl;

import com.college.sms.dto.DashboardStatsResponse;
import com.college.sms.repository.StudentRepository;
import com.college.sms.repository.UserRepository;
import com.college.sms.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    @Override
    public DashboardStatsResponse getStats(String currentUserName) {
        long totalUsers = userRepository.count();
        long activeUsers = userRepository.countByEnabledTrue();
        long disabledUsers = userRepository.countByEnabledFalse();
        long totalStudents = studentRepository.count();

        String welcome = "Welcome back, " + currentUserName + "!";

        return new DashboardStatsResponse(totalUsers, activeUsers, disabledUsers, totalStudents, welcome);
    }
}
