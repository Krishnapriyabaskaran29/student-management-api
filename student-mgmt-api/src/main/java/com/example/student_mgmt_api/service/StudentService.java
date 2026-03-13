package com.example.student_mgmt_api.service;

import com.example.student_mgmt_api.model.Student;
import com.example.student_mgmt_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Save student (Registration)
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // 2. Login Logic
    public Student login(String email, String password) {
        return studentRepository.findByEmail(email)
                .filter(s -> s.getPassword().equals(password))
                .orElse(null);
    }

    // 3. Get all students for Admin Table
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 4. Delete Student Logic
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // 5. Update Status Logic
    public void updateStudentStatus(Long id, String status) {
        Optional<Student> studentOpt = studentRepository.findById(id);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            student.setStatus(status);
            studentRepository.save(student);
        }
    }

    // Indha method-ah ippo correct-ah implement pannirukaen
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
}