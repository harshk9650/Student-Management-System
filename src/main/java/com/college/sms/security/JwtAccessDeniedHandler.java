package com.college.sms.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.college.sms.dto.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * Invoked when an authenticated user tries to access a resource their role doesn't permit
 * (e.g. a plain USER hitting an ADMIN-only endpoint). Returns a clean JSON 403.
 */
@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response,
                        AccessDeniedException accessDeniedException) throws IOException, ServletException {
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        ApiResponse<Object> body = ApiResponse.error("Forbidden: you do not have permission to access this resource");
        response.getWriter().write(objectMapper.writeValueAsString(body));
    }
}
