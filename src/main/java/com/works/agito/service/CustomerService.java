package com.works.agito.service;

import com.works.agito.dao.CustomerDao;
import com.works.agito.entity.Customer;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CustomerService {

    @Inject
    private CustomerDao customerDao;

    public Customer getEmail(String email) {
        // Email kontrol
        if (email == null || email.isEmpty()) {
            return null;
        }
        return customerDao.emailCheck(email);
    }

    // customer save
    public Customer save(Customer customer) {
        return customerDao.saveCustomer(customer);
    }

}
