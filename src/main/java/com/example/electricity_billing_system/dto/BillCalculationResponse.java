package com.example.electricity_billing_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BillCalculationResponse {

    private double totalPayableAmount;
}
