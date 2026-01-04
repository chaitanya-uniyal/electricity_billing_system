package com.example.electricity_billing_system.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.example.electricity_billing_system.dto.AdminAddCustomerRequest;
import com.example.electricity_billing_system.dto.CustomerRegistrationRequest;
import com.example.electricity_billing_system.entity.Consumer;
import com.example.electricity_billing_system.entity.Customer;
import com.example.electricity_billing_system.repository.ConsumerRepository;
import com.example.electricity_billing_system.repository.CustomerRepository;
import com.example.electricity_billing_system.util.PasswordUtil;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.*;


@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final PasswordUtil passwordUtil;
    private final ConsumerRepository consumerRepository;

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



    //////////////. US011. //////////////////////////////////////
    /// 
    
    public Map<String, Object> addCustomerByAdmin(AdminAddCustomerRequest request) {

    if (repository.existsByEmail(request.getEmail())) {
        throw new IllegalArgumentException("Email already exists");
    }

    if (repository.existsByConsumerNumber(request.getConsumerNumber())) {
        throw new IllegalArgumentException("Consumer Number already exists");
    }

    if (repository.existsByUserId(request.getUserId())) {
        throw new IllegalArgumentException("User ID already exists");
    }

    // Default password (admin generated)
    String defaultPassword = "Welcome@123";

    Customer customer = new Customer();
    customer.setFullName(request.getFullName());
    customer.setAddress(request.getAddress());
    customer.setConsumerNumber(request.getConsumerNumber());
    customer.setEmail(request.getEmail());
    customer.setMobileNumber(request.getMobileNumber());
    customer.setCustomerType(request.getCustomerType());
    customer.setUserId(request.getUserId());
    customer.setPasswordHash(passwordUtil.hash(defaultPassword));
    customer.setFirstLogin(true);
    customer.setElectricalSection(request.getElectricalSection());


    repository.save(customer);

    Map<String, Object> response = new HashMap<>();
    response.put("customerId", customer.getId());
    response.put("customerName", customer.getFullName());
    response.put("email", customer.getEmail());
    response.put(
        "message",
        "Customer added successfully. Please add one or more Consumer Nos to complete the setup."
    );

    return response;
}


////////////////. US012 //////////////////
public Map<String, Object> addConsumerToCustomer(
        Long customerId,
        String consumerNumber,
        String address,
        String mobileNumber,
        String email,
        String customerType) {

    Customer customer = repository.findById(customerId)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Customer not found. Please add the customer first."
                    ));

    if (consumerRepository.existsByConsumerNumber(consumerNumber)) {
        throw new IllegalArgumentException("Consumer Number already exists");
    }

    Consumer consumer = new Consumer();
    consumer.setConsumerNumber(consumerNumber);
    consumer.setAddress(address);
    consumer.setMobileNumber(mobileNumber);
    consumer.setEmail(email);
    consumer.setCustomerType(customerType);
    consumer.setCustomer(customer);
    consumer.setStatus("ACTIVE");


    consumerRepository.save(consumer);

    List<String> consumerNumbers =
            consumerRepository.findByCustomerId(customerId)
                    .stream()
                    .map(Consumer::getConsumerNumber)
                    .toList();

    Map<String, Object> response = new HashMap<>();
    response.put("message", "Consumer Number successfully linked to customer");
    response.put("customerId", customerId);
    response.put("linkedConsumerNumbers", consumerNumbers);

    return response;
}
//////////////////////. US013


public Page<Consumer> listConsumers(
        String customerType,
        String electricalSection,
        int page,
        int size) {

    Pageable pageable = PageRequest.of(page, size);

    if (customerType != null && electricalSection != null) {
        return consumerRepository
                .findByCustomerTypeAndCustomer_ElectricalSection(
                        customerType, electricalSection, pageable);
    }

    if (customerType != null) {
        return consumerRepository
                .findByCustomerType(customerType, pageable);
    }

    if (electricalSection != null) {
        return consumerRepository
                .findByCustomer_ElectricalSection(
                        electricalSection, pageable);
    }

    return consumerRepository.findAll(pageable);
}


////////////////////////. US014


public Map<String, Object> updateConsumer(
        String consumerNumber,
        Map<String, String> request) {

    Consumer consumer = consumerRepository.findByConsumerNumber(consumerNumber)
            .orElseThrow(() ->
                    new IllegalArgumentException("Consumer not found"));

    // Update editable Consumer fields
    consumer.setAddress(request.get("address"));
    consumer.setMobileNumber(request.get("mobileNumber"));
    consumer.setEmail(request.get("email"));
    consumer.setCustomerType(request.get("customerType"));

    // Update customer name if required
    if (request.get("fullName") != null) {
        Customer customer = consumer.getCustomer();
        customer.setFullName(request.get("fullName"));
        repository.save(customer);
    }

    consumerRepository.save(consumer);

    return Map.of(
            "message", "Consumer details updated successfully",
            "consumerNumber", consumer.getConsumerNumber()
    );
}

/////////////////.  US015


public Map<String, Object> updateConsumerStatus(
        String consumerNumber,
        String status) {

    Consumer consumer = consumerRepository.findByConsumerNumber(consumerNumber)
            .orElseThrow(() ->
                    new IllegalArgumentException("Consumer not found"));

    if (!status.equalsIgnoreCase("ACTIVE") &&
        !status.equalsIgnoreCase("INACTIVE")) {
        throw new IllegalArgumentException("Invalid status");
    }

    consumer.setStatus(status.toUpperCase());
    consumerRepository.save(consumer);

    return Map.of(
            "message",
            "Consumer " +
            (status.equalsIgnoreCase("ACTIVE")
                    ? "activated"
                    : "deactivated") +
            " successfully",
            "consumerNumber", consumerNumber,
            "currentStatus", consumer.getStatus()
    );
}


}
