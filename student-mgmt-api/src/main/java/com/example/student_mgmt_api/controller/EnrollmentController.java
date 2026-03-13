package com.example.student_mgmt_api.controller;
import com.example.student_mgmt_api.model.Enrollment;
import com.example.student_mgmt_api.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enrollment")
@CrossOrigin(origins = "*")
public class EnrollmentController {
    @Autowired
    private EnrollmentService service;

    @PostMapping("/confirm")
    public Enrollment confirmEnrollment(@RequestBody Enrollment enrollment) {
        return service.saveEnrollment(enrollment);
    }
}