package com.example.electricity_billing_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.electricity_billing_system.entity.Bill;

import java.util.List;

public interface BillRepository extends JpaRepository<Bill, Long> {

    List<Bill> findByConsumerNumber(String consumerNumber);

    Bill findByBillNumber(String billNumber);
}
