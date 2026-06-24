package com.example.medicinemanagement.controller;

import com.example.medicinemanagement.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin")
public class AdminController {
    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, String>>> dashboard() {
        return ResponseEntity.ok(
                ApiResponse.success(
                        "Admin dashboard accessed",
                        Map.of("message", "Welcome, ADMIN")
                )
        );
    }
}
