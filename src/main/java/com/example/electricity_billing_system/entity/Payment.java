package com.example.electricity_billing_system.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long paymentId;

    private String transactionId;
    private String receiptNumber;

    private LocalDateTime transactionDate;
    private String transactionType; // Credit / Debit
    private String transactionStatus; // Success / Failed

    private double amount;
    private String billNumber;
}
