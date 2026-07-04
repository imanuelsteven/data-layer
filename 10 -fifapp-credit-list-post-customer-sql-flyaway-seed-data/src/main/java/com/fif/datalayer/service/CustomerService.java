package com.fif.datalayer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fif.datalayer.dto.CreateCustomerRequest;
import com.fif.datalayer.entity.Customer;
import com.fif.datalayer.exception.CustomerNotFoundException;
import com.fif.datalayer.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

        private final CustomerRepository customerRepository;

        public Customer getCustomerById(Long id) {
                return customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
        }

        public List<Customer> getAllCustomer() {
                return customerRepository.findAll();
        }

        public Customer addCustomer(CreateCustomerRequest request) {
                return customerRepository.save(request);
        }
}
