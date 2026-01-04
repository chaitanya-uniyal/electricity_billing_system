package com.example.electricity_billing_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
    name = "customers",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "consumerNumber"),
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "userId")
    }
)
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 13)
    private String consumerNumber;

    @Column(nullable = false, length = 50)
    private String fullName;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, length = 10)
    private String mobileNumber;

    @Column(nullable = false)
    private String customerType; // Residential / Commercial

    @Column(nullable = false)
    private String electricalSection; // Office / Region

    @Column(nullable = false, unique = true, length = 20)
    private String userId;

    @Column(nullable = false)
    private String passwordHash;

    @Column(nullable = false)
    private boolean firstLogin;

}
