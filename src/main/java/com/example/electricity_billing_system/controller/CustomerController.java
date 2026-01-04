package com.example.electricity_billing_system.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.electricity_billing_system.dto.CustomerRegistrationRequest;
import com.example.electricity_billing_system.dto.CustomerRegistrationResponse;
import com.example.electricity_billing_system.entity.Customer;
import com.example.electricity_billing_system.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping("/register")
    public ResponseEntity<CustomerRegistrationResponse> register(
            @Valid @RequestBody CustomerRegistrationRequest request) {

        Customer customer = service.register(request);

        return ResponseEntity.ok(
                new CustomerRegistrationResponse(
                        customer.getId(),
                        customer.getFullName(),
                        customer.getEmail(),
                        "Registration successful"));
    }

    @GetMapping("/test")
    public String test() {
        return "Customer controller working";
    }

}
