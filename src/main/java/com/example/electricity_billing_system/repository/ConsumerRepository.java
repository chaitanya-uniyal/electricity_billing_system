/////////////// US012. //////////////

package com.example.electricity_billing_system.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.electricity_billing_system.entity.Consumer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

import java.util.Optional;


public interface ConsumerRepository extends JpaRepository<Consumer, Long> {

    boolean existsByConsumerNumber(String consumerNumber);

    List<Consumer> findByCustomerId(Long customerId);

    Page<Consumer> findByCustomerType(
        String customerType,
        Pageable pageable
);

Page<Consumer> findByCustomer_ElectricalSection(
        String electricalSection,
        Pageable pageable
);

Page<Consumer> findByCustomerTypeAndCustomer_ElectricalSection(
        String customerType,
        String electricalSection,
        Pageable pageable
);

Optional<Consumer> findByConsumerNumber(String consumerNumber);




}
