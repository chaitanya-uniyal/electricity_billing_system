package com.example.electricity_billing_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerRegistrationResponse {

    private Long customerId;
    private String customerName;
    private String email;
    private String message;
}
