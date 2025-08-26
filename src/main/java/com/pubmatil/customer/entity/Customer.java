package com.pubmatil.customer.entity;


import jakarta.persistence.*;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Table(name = "customer")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="customer_id")
    private Long customerId;

    @Column(length =20, name="customer_name", nullable = false)
    @NotNull(message = "Customer name should be entered")
    private String customerName;

    @Column(length =10, name="customer_dob")
    private String customerDob;

    @Column(length =6, name="customer_gender", nullable = false)
    @NotNull(message = "Please select your gender")
    private String customerGender;


    @Column(length =10, name="customer_mobile", nullable = false)
    @NotNull(message = "Enter your mobile number")
    private String customerMobileNo;

    @Column(length =20, name="customer_email")
    private String customerEmail;

    @Column(length = 50, name = "customer_address")
    @NotNull(message = "Enter the customer address")
    private String customerAddress;


}
