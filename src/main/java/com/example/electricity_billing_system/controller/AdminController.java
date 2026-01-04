package com.example.electricity_billing_system.controller;

import lombok.RequiredArgsConstructor;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.electricity_billing_system.dto.AdminAddCustomerRequest;
import com.example.electricity_billing_system.entity.Consumer;
import com.example.electricity_billing_system.service.CustomerService;

import org.springframework.data.domain.Page;


@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final CustomerService customerService;


    /////////////////////////US011
    @PostMapping("/add-customer")
    public ResponseEntity<?> addNewCustomer(
            @RequestBody AdminAddCustomerRequest request) {

        return ResponseEntity.ok(
                customerService.addCustomerByAdmin(request)
        );
    }


    //////////////////// US012
    
    @PostMapping("/add-consumer")
public ResponseEntity<?> addNewConsumer(
        @RequestParam Long customerId,
        @RequestBody Map<String, String> request) {

    return ResponseEntity.ok(
            customerService.addConsumerToCustomer(
                    customerId,
                    request.get("consumerNumber"),
                    request.get("address"),
                    request.get("mobileNumber"),
                    request.get("email"),
                    request.get("customerType")
            )
    );
}

///////////////////// US013. 


@GetMapping("/consumers")
public ResponseEntity<Page<Consumer>> getConsumers(
        @RequestParam(required = false) String customerType,
        @RequestParam(required = false) String electricalSection,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "5") int size) {

    return ResponseEntity.ok(
            customerService.listConsumers(
                    customerType,
                    electricalSection,
                    page,
                    size
            )
    );
}
////////////////////US014

@PutMapping("/consumers/{consumerNumber}")
public ResponseEntity<?> updateConsumer(
        @PathVariable String consumerNumber,
        @RequestBody Map<String, String> request) {

    return ResponseEntity.ok(
            customerService.updateConsumer(consumerNumber, request)
    );
}

//////////////////// US015 

@PutMapping("/consumers/{consumerNumber}/status")
public ResponseEntity<?> updateConsumerStatus(
        @PathVariable String consumerNumber,
        @RequestParam String status) {

    return ResponseEntity.ok(
            customerService.updateConsumerStatus(
                    consumerNumber, status)
    );
}


}



