package com.fif.datalayer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fif.datalayer.dao.CustomerDao;
import com.fif.datalayer.entity.Customer;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

        private final CustomerDao customerDao;

        @Override
        public List<Customer> findAll() {
                return customerDao.findAll();
        }

        @Override
        public Customer findById(Long id) {
                return customerDao.findById(id);
        }

        @Override
        public List<Customer> findByFullNameAfter(String fullName) {
                return customerDao.findByFullNameAfter(fullName);
        }

        @Override
        public List<Customer> findByFullNameBefore(String fullName) {
                return customerDao.findByFullNameBefore(fullName);
        }

}
