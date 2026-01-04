package com.example.electricity_billing_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.electricity_billing_system.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    boolean existsByUserId(String userId);
    boolean existsByEmail(String email);
    boolean existsByConsumerNumber(String consumerNumber);

    Customer findByUserId(String userId);

    Customer findByConsumerNumber(String consumerNumber);


}
