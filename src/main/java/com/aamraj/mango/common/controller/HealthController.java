package com.aamraj.mango.common.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Health Check Controller for API Status
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class HealthController {
    
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Aamraj Mango Delivery Platform API is running successfully");
        response.put("timestamp", LocalDateTime.now());
        response.put("version", "1.0.0");
        response.put("platform", "Spring Boot 3.5.7");
        response.put("database", "PostgreSQL 17");
        
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/")
    public ResponseEntity<Map<String, String>> welcome() {
        Map<String, String> response = new HashMap<>();
        response.put("message", "Welcome to Aamraj Mango Delivery Platform API");
        response.put("documentation", "/swagger-ui.html");
        
        return ResponseEntity.ok(response);
    }
}