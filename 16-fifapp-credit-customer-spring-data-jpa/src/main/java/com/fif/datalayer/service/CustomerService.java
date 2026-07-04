package com.fif.datalayer.service;

import java.util.List;

import com.fif.datalayer.entity.Customer;

public interface CustomerService {

    List<Customer> findAll();

    Customer findById(Long id);

    Customer save(Customer customer);

    void deleteById(Long id);

}
