package com.fif.datalayer.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.entity.Customer;

@RestController
@RequestMapping("api/customers")
public class CustomerController {

    @GetMapping("/{id}")
    public Customer getCustomerById(@PathVariable Long id) {
        return Customer.builder()
                .id(1)
                .fullName("Steven")
                .identityNumber("3320071908040001")
                .phoneNumber("085876904333")
                .build();
    }

    @GetMapping
    public List<Customer> getAllCustomer() {
        return List.of(
                Customer.builder()
                        .id(1)
                        .fullName("Steven")
                        .identityNumber("3320071908040001")
                        .phoneNumber("085876904333")
                        .build(),
                Customer.builder()
                        .id(2)
                        .fullName("Andy")
                        .identityNumber("3320071908040002")
                        .phoneNumber("085876904111")
                        .build(),
                Customer.builder()
                        .id(3)
                        .fullName("Risjad")
                        .identityNumber("3320071908040003")
                        .phoneNumber("085876904222")
                        .build());
    }
}
