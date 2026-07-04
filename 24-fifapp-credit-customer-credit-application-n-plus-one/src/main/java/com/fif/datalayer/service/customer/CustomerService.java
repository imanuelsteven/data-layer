package com.fif.datalayer.service.customer;

import java.util.List;
import java.util.Optional;

import com.fif.datalayer.dto.customer.CreateCustomerRequest;
import com.fif.datalayer.dto.customer.CustomerResponse;
import com.fif.datalayer.entity.Customer;

public interface CustomerService {

    public List<CustomerResponse> findAll();

    public CustomerResponse findById(Long id);

    public CustomerResponse createCustomer(CreateCustomerRequest request);

    public void deleteById(Long id);

    public Optional<Customer> findByEmailUsingJpql(String email);

}
