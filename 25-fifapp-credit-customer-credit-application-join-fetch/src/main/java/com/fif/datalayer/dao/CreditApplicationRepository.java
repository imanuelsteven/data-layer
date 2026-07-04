package com.fif.datalayer.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.fif.datalayer.entity.CreditApplication;
import java.util.List;

public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {

    @Query("""
            select creditApplication
            from CreditApplication creditApplication
            join fetch creditApplication.customer
            join fetch creditApplication.vehicle
            """)
    List<CreditApplication> findAllWithCustomerAndVehicle();

    @Query("""
            select creditApplication
            from CreditApplication creditApplication
            join fetch creditApplication.customer
            join fetch creditApplication.vehicle
            where creditApplication.status = :status
            """)

    List<CreditApplication> findByStatusWithCustomerAndVehicle(String status);

}
