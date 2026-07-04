package com.fif.datalayer.service;

import java.util.List;
import java.util.Optional;

import com.fif.datalayer.entity.Customer;

public interface CustomerService {

    public List<Customer> findAll();

    public Customer findById(Long id);

    public Customer save(Customer customer);

    public void deleteById(Long id);

    public Optional<Customer> findByEmailUsingJpql(String email);

}
