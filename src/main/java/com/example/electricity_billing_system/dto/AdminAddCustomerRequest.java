///////////// US011


package com.example.electricity_billing_system.dto;

import lombok.Data;

@Data
public class AdminAddCustomerRequest {

    private String fullName;
    private String address;
    private String consumerNumber;
    private String email;
    private String mobileNumber;
    private String customerType;
    private String userId;

     private String electricalSection;
}
