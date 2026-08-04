package com.college.sms.service;

import com.college.sms.dto.DashboardStatsResponse;

public interface DashboardService {
    DashboardStatsResponse getStats(String currentUserName);
}
