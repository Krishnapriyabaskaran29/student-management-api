package com.example.student_mgmt_api.controller;

import com.example.student_mgmt_api.model.Enrollment;
import com.example.student_mgmt_api.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private AdminService adminService;

    /**
     * 1. Admin Login (Static login for Priya)
     * URL: POST http://localhost:8080/api/admin/login
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");

        // Requirement: username 'priya' and password 'priya29'
        if ("priya".equals(username) && "priya29".equals(password)) {
            return ResponseEntity.ok(Map.of("message", "Login Success", "role", "ADMIN"));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Admin Credentials");
    }

    /**
     * 2. Fetch All Enrollments
     * URL: GET http://localhost:8080/api/admin/all
     */
    @GetMapping("/all")
    public List<Enrollment> getAll() {
        return adminService.getAll();
    }

    /**
     * 3. Search Enrollment by Student ID
     * URL: GET http://localhost:8080/api/admin/search/{id}
     */
    @GetMapping("/search/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        // Enrollment findByStudentId logic unga service-la irukanum
        Optional<Enrollment> enrollment = adminService.getById(id);
        if (enrollment.isPresent()) {
            return ResponseEntity.ok(enrollment.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID not found");
    }

    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        return adminService.getStats();
    }
}