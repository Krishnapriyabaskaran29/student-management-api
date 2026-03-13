package com.example.student_mgmt_api.controller;

import com.example.student_mgmt_api.model.Course;
import com.example.student_mgmt_api.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course")
@CrossOrigin(origins = "*") // Frontend kooda connect panna mukkkiyamaana line
public class CourseController {

    @Autowired
    private CourseService courseService;

    // 1. Ella courses-ahyum fetch panna (GET)
    @GetMapping("/all")
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // 2. Admin: Pudhu course add panna (POST)
    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course) {
        return courseService.addCourse(course);
    }

    // 3. Admin: Course-ah delete panna (DELETE)
    @DeleteMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
        return "Course deleted successfully";
    }
}