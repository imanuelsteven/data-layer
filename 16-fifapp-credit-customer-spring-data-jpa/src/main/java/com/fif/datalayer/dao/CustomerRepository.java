package com.fif.datalayer.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fif.datalayer.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {


}
