package com.example.student_mgmt_api.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.student_mgmt_api.model.Enrollment;
import com.example.student_mgmt_api.repository.AdminRepository; // Inga AdminRepository use pannunga

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.HashMap;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository; // Repository name mismatch fix

    // 1. Ella enrollments-ayum eduka
    public List<Enrollment> getAll() {
        return adminRepository.findAll();
    }

    // 2. Dashboard stats (Total count)
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("totalEnrollments", adminRepository.count());
        return stats;
    }

    // 3. ID-ya vachi fetch panna (Search logic)
    public Optional<Enrollment> getById(Long id) {
        // Repository-la irukura inbuilt findById use panrom
        return adminRepository.findById(id);
    }
}