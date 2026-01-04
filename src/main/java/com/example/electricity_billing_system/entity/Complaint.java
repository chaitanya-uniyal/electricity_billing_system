package com.example.electricity_billing_system.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long complaintId;

    private String complaintType;
    private String category;

    @Column(length = 500)
    private String description;

    private String preferredContactMethod; // Email / Phone
    private String contactDetails;

    private String status; // Registered / In Progress / Resolved
    private LocalDateTime createdAt;
}
