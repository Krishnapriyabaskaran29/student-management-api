package com.example.student_mgmt_api.controller;

import com.example.student_mgmt_api.model.Student;
import com.example.student_mgmt_api.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins = "*") // Frontend connect aaga
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 1. Student Registration
     * User register pannumbodhu course/fee columns empty-ah irukkum.
     */
    @PostMapping("/register")
    public ResponseEntity<Student> register(@RequestBody Student student) {
        Student savedStudent = studentService.saveStudent(student);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    /**
     * 2. Student Login
     * Idhu frontend-ku student object-ah (with ID) anuppum.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginData) {
        String email = loginData.get("email");
        String password = loginData.get("password");

        Student student = studentService.login(email, password);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Email or Password");
    }

    /**
     * 3. Update Enrollment (PUT)
     * INDHA METHOD MATTUM DHAAN IRUKANUM. 
     * Neenga keta 'updateEnrollment1' edhavadhu irundha adhai thookidunga.
     */
    @PutMapping("/update-enrollment/{id}")
    public ResponseEntity<?> updateEnrollment(@PathVariable Long id, @RequestBody Map<String, Object> data) {
        Optional<Student> studentOpt = studentService.getStudentById(id);
        
        if (studentOpt.isPresent()) {
            Student s = studentOpt.get();
            
            // Database update logic
            s.setCourse((String) data.get("course"));
            // Double value handling
            if(data.get("fee") != null) {
                s.setFee(Double.valueOf(data.get("fee").toString()));
            }
            s.setPaymentMode((String) data.get("paymentMode"));
            s.setStatus("COMPLETED"); 
            
            Student updatedStudent = studentService.saveStudent(s);
            return ResponseEntity.ok(updatedStudent);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student not found");
    }

    /**
     * 4. Get All Students (For Admin Dashboard)
     */
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    /**
     * 5. Search Student by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);
        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Student ID not found");
    }
}