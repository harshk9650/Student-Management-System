package com.college.sms;

import com.college.sms.entity.Role;
import com.college.sms.entity.User;
import com.college.sms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
@RequiredArgsConstructor
public class SmsApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmsApplication.class, args);
    }

    /**
     * Seeds a default ADMIN account on first startup so there is always a way
     * to log in and manage the system without touching the database by hand.
     * Credentials are read from application.properties (app.admin.*).
     */
    @Bean
    CommandLineRunner seedDefaultAdmin(UserRepository userRepository,
                                        PasswordEncoder passwordEncoder,
                                        @Value("${app.admin.default-email}") String adminEmail,
                                        @Value("${app.admin.default-password}") String adminPassword,
                                        @Value("${app.admin.default-name}") String adminName) {
        return args -> {
            if (userRepository.existsByEmail(adminEmail)) {
                return;
            }
            User admin = User.builder()
                    .name(adminName)
                    .email(adminEmail)
                    .password(passwordEncoder.encode(adminPassword))
                    .role(Role.ADMIN)
                    .enabled(true)
                    .build();
            userRepository.save(admin);
            System.out.println("==============================================");
            System.out.println(" Default admin created:");
            System.out.println(" Email:    " + adminEmail);
            System.out.println(" Password: " + adminPassword);
            System.out.println(" Please change this password after first login.");
            System.out.println("==============================================");
        };
    }
}
