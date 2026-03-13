package com.example.student_mgmt_api.service;
import com.example.student_mgmt_api.model.Course;
import com.example.student_mgmt_api.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    @Autowired private CourseRepository repository;

    public List<Course> getAllCourses() { return repository.findAll(); }
    public Course addCourse(Course c) { return repository.save(c); }
    public void deleteCourse(Long id) { repository.deleteById(id); }
}