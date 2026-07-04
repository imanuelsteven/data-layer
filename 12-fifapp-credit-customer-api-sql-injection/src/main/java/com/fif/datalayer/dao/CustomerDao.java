package com.fif.datalayer.dao;

import java.util.List;

import com.fif.datalayer.entity.Customer;

public interface CustomerDao {

    List<Customer> findAll();

    Customer findById(Long id);

    List<Customer> findByFullNameBefore(String fullName);

    List<Customer> findByFullNameAfter(String fullName);

}
