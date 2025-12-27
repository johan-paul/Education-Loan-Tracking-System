package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo custRepo;

    public Customer createCustomer(Customer cust) {
        return custRepo.save(cust);
    }

    public List<Customer> getCustomers() {
        return custRepo.findAll();
    }

    public Customer getCustById(long id) {
        return custRepo.findById(id).orElse(null);
    }

    public Customer updateCustomer(long id, Customer customer) {
        Optional<Customer> cust = custRepo.findById(id);
        if (cust.isPresent()) {
            Customer c = cust.get();
            c.setCustomerName(customer.getCustomerName());
            c.setEmail(customer.getEmail());
            c.setPhoneNumber(customer.getPhoneNumber());
            c.setAddress(customer.getAddress());
            c.setCreditScore(customer.getCreditScore());
            return custRepo.save(c);
        }
        return null;
    }
}
