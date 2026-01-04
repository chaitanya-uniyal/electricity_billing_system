package com.example.electricity_billing_system.dto;

import lombok.Data;

@Data
public class ComplaintRequest {

    private String complaintType;
    private String category;
    private String description;
    private String preferredContactMethod;
    private String contactDetails;
}
