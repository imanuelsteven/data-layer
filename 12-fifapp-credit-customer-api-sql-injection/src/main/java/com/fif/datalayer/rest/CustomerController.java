package com.fif.datalayer.rest;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.common.Exception.CustomerNotFoundException;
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
                Customer customer = customerService.findById(id);

                if (customer == null) {
                        throw new CustomerNotFoundException(id);
                }
                return customer;
        }

        @GetMapping
        public List<Customer> getAllCustomer() {
                return customerService.findAll();
        }

        @GetMapping("search/after")
        public List<Customer> findByFullNameAfter(String fullName) {
                return customerService.findByFullNameAfter(fullName);
        }

        @GetMapping("search/before")
        public List<Customer> findByFullNameBefore(String fullName) {
                return customerService.findByFullNameBefore(fullName);
        }

        // @PostMapping
        // public Customer addCustomer(@Valid @RequestBody CreateCustomerRequest
        // request) {
        // return customerService.addCustomer(request);
        // }
}
