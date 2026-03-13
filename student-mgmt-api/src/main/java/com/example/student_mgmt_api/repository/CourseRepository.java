package com.example.student_mgmt_api.repository;
import com.example.student_mgmt_api.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}