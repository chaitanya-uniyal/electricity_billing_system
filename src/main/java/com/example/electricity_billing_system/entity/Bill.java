package com.example.electricity_billing_system.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "bills")
@Data
public class Bill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String consumerNumber;
    private String billNumber;

    private String paymentStatus; // Paid / Unpaid
    private String connectionType; // Domestic / Commercial
    private String connectionStatus; // Connected / Disconnected

    private String mobileNumber;

    private String billPeriod;
    private LocalDate billDate;
    private LocalDate dueDate;
    private LocalDate disconnectionDate;

    private double dueAmount;
}
