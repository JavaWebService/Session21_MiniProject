package com.example.medicinemanagement.config;

import com.example.medicinemanagement.entity.Role;
import com.example.medicinemanagement.entity.User;
import com.example.medicinemanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner initializeUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (!userRepository.existsByUsername("admin")) {
                userRepository.save(
                        new User(
                                "admin",
                                passwordEncoder.encode("admin123"),
                                "admin@medicine.local",
                                Role.ADMIN
                        )
                );
            }

            if (!userRepository.existsByUsername("user")) {
                userRepository.save(
                        new User(
                                "user",
                                passwordEncoder.encode("user123"),
                                "user@medicine.local",
                                Role.USER
                        )
                );
            }
        };
    }
}
