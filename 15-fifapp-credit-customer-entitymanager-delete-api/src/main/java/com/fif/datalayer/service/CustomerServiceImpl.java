package com.fif.datalayer.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.fif.datalayer.dao.CustomerDao;
import com.fif.datalayer.entity.Customer;

import jakarta.transaction.Transactional;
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

        @Transactional
        @Override
        public Customer save(Customer customer) {
                return customerDao.save(customer);
        }

        @Transactional
        @Override
        public void deleteById(Long id) {
                customerDao.deleteById(id);
        }

}
