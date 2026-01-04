package com.example.electricity_billing_system.service;

import org.springframework.stereotype.Service;

import com.example.electricity_billing_system.dto.HomePageResponse;
import com.example.electricity_billing_system.entity.Customer;
import com.example.electricity_billing_system.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class HomeService {

    private final CustomerRepository customerRepository;

    public HomePageResponse getHomePage(String userId) {

        Customer customer = customerRepository.findByUserId(userId);

        if (customer == null) {
            throw new IllegalArgumentException("Invalid user");
        }

        // TEMP: mock bill data (until Bills module is built)
        return new HomePageResponse(
                customer.getFullName(),
                customer.getConsumerNumber(),
                customer.getAddress(),
                "Dec 2025",
                "15-Jan-2026",
                1240.50,
                false
        );
    }
}
