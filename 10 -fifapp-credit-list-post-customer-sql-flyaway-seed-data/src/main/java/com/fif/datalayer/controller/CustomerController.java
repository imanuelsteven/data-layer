package com.fif.datalayer.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.dto.CreateCustomerRequest;
import com.fif.datalayer.entity.Customer;
import com.fif.datalayer.service.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/customers")
@RequiredArgsConstructor
public class CustomerController {
        private final CustomerService customerService;

        @GetMapping("/{id}")
        public Customer getCustomerById(@PathVariable Long id) {
                return customerService.getCustomerById(id);
        }

        @GetMapping
        public List<Customer> getAllCustomer() {
                return customerService.getAllCustomer();
        }
        
        @PostMapping
        public Customer addCustomer(@Valid @RequestBody CreateCustomerRequest request) {
                return customerService.addCustomer(request);
        }
}
