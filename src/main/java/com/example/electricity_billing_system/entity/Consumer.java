///////////////    US012    ////////////

package com.example.electricity_billing_system.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(
    name = "consumers",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "consumerNumber")
    }
)
@Data
public class Consumer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 13)
    private String consumerNumber;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false, length = 10)
    private String mobileNumber;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String customerType;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false)
private String status; // ACTIVE / INACTIVE

}
