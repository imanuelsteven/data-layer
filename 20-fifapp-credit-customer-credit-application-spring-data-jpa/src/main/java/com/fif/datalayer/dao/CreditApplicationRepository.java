package com.fif.datalayer.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fif.datalayer.entity.CreditApplication;

public interface CreditApplicationRepository extends JpaRepository <CreditApplication, Long>{
    
}
