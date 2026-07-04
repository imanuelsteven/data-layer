package com.fif.datalayer.service.customer;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import com.fif.datalayer.common.Exception.CustomerNotFoundException;
import com.fif.datalayer.common.Exception.Utils;
import com.fif.datalayer.dao.CustomerRepository;
import com.fif.datalayer.dto.customer.CreateCustomerRequest;
import com.fif.datalayer.dto.customer.CustomerResponse;
import com.fif.datalayer.entity.Customer;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

        private final CustomerRepository customerRepository;
        private final Utils utils;

        @Override
        public List<CustomerResponse> findAll() {
                List<Customer> customers = customerRepository.findAll();
                return customers.stream()
                                .map(utils::toResponseCustomer)
                                .toList();
        }

        @Override
        public CustomerResponse findById(Long id) {
                Customer customer = customerRepository.findById(id)
                                .orElseThrow(() -> new CustomerNotFoundException(id));
                return utils.toResponseCustomer(customer);
        }

        @Transactional
        @Override
        public CustomerResponse createCustomer(CreateCustomerRequest request) {

                Customer savedCustomer = Customer.builder()
                                .fullName(request.getFullName())
                                .email(request.getEmail())
                                .phoneNumber(request.getPhoneNumber())
                                .build();
                customerRepository.save(savedCustomer);

                return utils.toResponseCustomer(savedCustomer);
        }

        @Transactional
        @Override
        public void deleteById(Long id) {
                customerRepository.deleteById(id);
        }

        @Override
        public Optional<Customer> findByEmailUsingJpql(String email) {
                return customerRepository.findByEmailUsingJpql(email);
        }

}
