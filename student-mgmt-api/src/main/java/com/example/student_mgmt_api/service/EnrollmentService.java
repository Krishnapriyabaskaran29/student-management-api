package com.example.student_mgmt_api.service;
import com.example.student_mgmt_api.model.Enrollment;
import com.example.student_mgmt_api.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository repository;

    public Enrollment saveEnrollment(Enrollment enrollment) {
        enrollment.setStatus("CONFIRMED");
        return repository.save(enrollment);
    }
}