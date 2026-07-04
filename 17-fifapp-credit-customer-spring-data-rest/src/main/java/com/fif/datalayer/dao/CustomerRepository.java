package com.fif.datalayer.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.fif.datalayer.entity.Customer;

@RepositoryRestResource(path = "pelanggan")
public interface CustomerRepository extends JpaRepository<Customer, Long> {

    @Query("""
            select customer
            from Customer customer
            where customer.email = :email
            """)
    Optional<Customer> findByEmailUsingJpql(@Param("email") String email);

}
