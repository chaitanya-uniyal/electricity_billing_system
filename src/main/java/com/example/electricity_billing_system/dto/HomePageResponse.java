package com.example.electricity_billing_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class HomePageResponse {

    // Welcome Section
    private String customerName;

    // Profile Info
    private String consumerNumber;
    private String address;

    // Current Bill Summary
    private String billingPeriod;
    private String dueDate;
    private double amountDue;
    private boolean billPaid;
}
