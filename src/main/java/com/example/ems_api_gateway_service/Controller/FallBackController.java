package com.example.ems_api_gateway_service.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/fallback")
public class FallBackController {

    @GetMapping("/auth")
    public ResponseEntity<Map<String, String>> authFallback() {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Authentication service is unavailable");
        error.put("code", "SERVICE_UNAVAILABLE");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
    }

    @GetMapping("/employee")
    public ResponseEntity<Map<String, String>> employeeFallback() {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Employee service is unavailable");
        error.put("code", "SERVICE_UNAVAILABLE");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
    }

    @GetMapping("/department")
    public ResponseEntity<Map<String, String>> departmentFallback() {
        Map<String, String> error = new HashMap<>();
        error.put("error", "Department service is unavailable");
        error.put("code", "SERVICE_UNAVAILABLE");
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(error);
    }


}