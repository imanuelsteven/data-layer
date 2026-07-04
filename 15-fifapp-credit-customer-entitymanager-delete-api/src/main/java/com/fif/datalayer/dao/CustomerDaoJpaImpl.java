package com.fif.datalayer.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.fif.datalayer.entity.Customer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class CustomerDaoJpaImpl implements CustomerDao {

    private final EntityManager entityManager;

    public CustomerDaoJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Customer> findAll() {
        TypedQuery<Customer> query = entityManager.createQuery("from Customer", Customer.class);

        return query.getResultList();
    }

    @Override
    public Customer findById(Long id) {
        return entityManager.find(Customer.class, id);
    }

    @Override
    public Customer save(Customer customer) {
        return entityManager.merge(customer);
    }

    @Override
    public void deleteById(Long id) {
        Customer customerToDelete = findById(id);
        entityManager.remove(customerToDelete);
    }
}