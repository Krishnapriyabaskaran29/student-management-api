package com.example.student_mgmt_api.repository;

import com.example.student_mgmt_api.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Login logic-kaaga email vachu student-ah find panna indha method help pannum.
     * Spring Data JPA idhukaana SQL query-ah automatic-ah generate pannidum.
     */
    Optional<Student> findByEmail(String email);

    // Neenga future-la phone number vachu search pannanum-nu nenechaa:
    // Optional<Student> findByPhone(String phone);
}