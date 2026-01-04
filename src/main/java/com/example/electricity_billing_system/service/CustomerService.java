package com.example.electricity_billing_system.service;

import org.springframework.stereotype.Service;

import com.example.electricity_billing_system.dto.CustomerRegistrationRequest;
import com.example.electricity_billing_system.entity.Customer;
import com.example.electricity_billing_system.repository.CustomerRepository;
import com.example.electricity_billing_system.util.PasswordUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final PasswordUtil passwordUtil;

    public Customer register(CustomerRegistrationRequest request) {

        if (!request.getPassword().equals(request.getConfirmPassword())) {
            throw new IllegalArgumentException("Passwords do not match.");
        }

        if (repository.existsByUserId(request.getUserId())) {
            throw new IllegalArgumentException(
                "User ID already exists. Please choose a different User ID."
            );
        }

        if (repository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Incorrect email format.");
        }

        if (repository.existsByConsumerNumber(request.getConsumerNumber())) {
            throw new IllegalArgumentException("Please enter a valid Consumer Number.");
        }

        Customer customer = new Customer();
        customer.setConsumerNumber(request.getConsumerNumber());
        customer.setFullName(request.getFullName());
        customer.setAddress(request.getAddress());
        customer.setEmail(request.getEmail());
        customer.setMobileNumber(request.getMobileNumber());
        customer.setCustomerType(request.getCustomerType());
        customer.setElectricalSection(request.getElectricalSection());
        customer.setUserId(request.getUserId());
        customer.setPasswordHash(passwordUtil.hash(request.getPassword()));

        return repository.save(customer);
    }
}
