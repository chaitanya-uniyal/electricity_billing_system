package com.example.electricity_billing_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.electricity_billing_system.entity.Complaint;

import java.util.List;


public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByStatus(String status);

    // List<Complaint> findAll();
}
