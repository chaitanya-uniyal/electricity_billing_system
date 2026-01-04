package com.example.electricity_billing_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.electricity_billing_system.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
