package com.example.electricity_billing_system.dto;

import lombok.Data;

import java.util.List;

@Data
public class BillCalculationRequest {

    private List<String> billNumbers;
}
