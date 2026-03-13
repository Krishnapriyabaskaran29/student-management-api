package com.example.student_mgmt_api.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentName;
    private String courseName;
    private String paymentMode;
    private String feeAmount;
    private String status; // "CONFIRMED"
}