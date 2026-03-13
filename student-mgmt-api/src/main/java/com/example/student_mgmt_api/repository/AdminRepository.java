package com.example.student_mgmt_api.repository;

import com.example.student_mgmt_api.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdminRepository extends JpaRepository<Enrollment, Long> {

    // Requirement: Student ID-ya vachi Enrollment record-ah fetch panna
    // Unga Enrollment model-la 'student' nu oru field irundha idhu work aagum
    // Optional<Enrollment> findByStudentId(Long studentId);
    
    // Oru vela enrollment ID-ya vachi fetch panna basic findById(Long id) podhum.
}