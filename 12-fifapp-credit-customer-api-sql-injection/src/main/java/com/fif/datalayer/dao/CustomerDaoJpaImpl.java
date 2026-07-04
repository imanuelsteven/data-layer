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

    /**
     * Intentionally unsafe: used only to demonstrate SQL injection in a local lab.
     * Never construct SQL by concatenating data received from a request.
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<Customer> findByFullNameBefore(String fullName) {
        String sql = "select * from customers where full_name = '" + fullName + "'";

        return entityManager.createNativeQuery(sql, Customer.class).getResultList();
    }

    /**
     * Safe version: the value is bound as data, so it cannot alter the SQL syntax.
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<Customer> findByFullNameAfter(String fullName) {
        String sql = "select * from customers where full_name = :fullName";

        return entityManager.createNativeQuery(sql, Customer.class)
                .setParameter("fullName", fullName)
                .getResultList();
    }

}