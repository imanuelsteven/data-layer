package com.fif.datalayer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;

import com.fif.datalayer.common.Exception.CustomerNotFoundException;
import com.fif.datalayer.dao.CustomerRepository;
import com.fif.datalayer.entity.Customer;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

        private final CustomerRepository customerRepository;

        @Override
        public List<Customer> findAll() {
                return customerRepository.findAll();
        }

        @Override
        public Customer findById(Long id) {
                return customerRepository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
        }

        @Transactional
        @Override
        public Customer save(Customer customer) {
                return customerRepository.save(customer);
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
