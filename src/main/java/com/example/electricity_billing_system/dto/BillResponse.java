package com.example.electricity_billing_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class BillResponse {

    private String consumerNumber;
    private String billNumber;
    private String paymentStatus;
    private String connectionType;
    private String connectionStatus;
    private String mobileNumber;
    private String billPeriod;
    private LocalDate billDate;
    private LocalDate dueDate;
    private LocalDate disconnectionDate;
    private double dueAmount;
}
