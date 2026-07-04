package com.fif.datalayer.rest;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fif.datalayer.common.Exception.CustomerNotFoundException;
import com.fif.datalayer.dto.customer.CreateCustomerRequest;
import com.fif.datalayer.dto.customer.CustomerResponse;
import com.fif.datalayer.entity.Customer;
import com.fif.datalayer.service.customer.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/customers")
@RequiredArgsConstructor
public class CustomerController {
        private final CustomerService customerService;

        @GetMapping("/{id}")
        public CustomerResponse getCustomerById(@PathVariable Long id) {
                CustomerResponse customer = customerService.findById(id);

                if (customer == null) {
                        throw new CustomerNotFoundException(id);
                }
                return customer;
        }

        @GetMapping
        public List<CustomerResponse> getAllCustomer() {
                return customerService.findAll();
        }

        @PostMapping
        public CustomerResponse createCustomer(@RequestBody CreateCustomerRequest request) {
                return customerService.createCustomer(request);
        }

        // @PutMapping
        // public Customer updateCustomer(@RequestBody Customer customer) {
        // Customer existingCustomer = customerService.findById(customer.getId());

        // if (existingCustomer == null) {
        // throw new CustomerNotFoundException(customer.getId());
        // }

        // return customerService.createCustomer(customer);
        // }

        @DeleteMapping("/{id}")
        public String deleteCustomerById(@PathVariable Long id) {
                customerService.deleteById(id);
                return "Customer Deleted With Id " + id;
        }

        @GetMapping("/search")
        public Customer searchCustomerByEmail(@RequestParam String email) {
                return customerService.findByEmailUsingJpql(email)
                                .orElseThrow(() -> new CustomerNotFoundException(email));
        }

        // @PostMapping
        // public Customer addCustomer(@Valid @RequestBody CreateCustomerRequest
        // request) {
        // return customerService.addCustomer(request);
        // }
}
