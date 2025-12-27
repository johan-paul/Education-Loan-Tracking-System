package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService custService;

    @Autowired
    private CustomerRepo customerRepo;

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        return new ResponseEntity<>(custService.createCustomer(customer), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getCustomers() {
        return ResponseEntity.ok(custService.getCustomers());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable long id) {
        if (!customerRepo.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found");
        }
        customerRepo.deleteById(id);
        return ResponseEntity.ok("Customer deleted successfully");
    }


    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable long id) {
        Customer cust = custService.getCustById(id);
        return cust == null ? new ResponseEntity<>(HttpStatus.NOT_FOUND) : ResponseEntity.ok(cust);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable long id, @RequestBody Customer customer) {
        Customer updated = custService.updateCustomer(id, customer);
        return updated == null ? new ResponseEntity<>(HttpStatus.NOT_FOUND) : ResponseEntity.ok(updated);
    }

    @GetMapping("/page/{page}/{size}")
    public Page<Customer> getCustomersWithPagination(@PathVariable int page, @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size);
        return customerRepo.findAll(pageable);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getCustomerByEmail(@PathVariable String email) {
        return customerRepo.findByEmail(email)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).body("Customer not found"));
    }

    @GetMapping("/creditScore/{score}")
    public ResponseEntity<?> getCustomersByCreditScore(@PathVariable double score) {
        List<Customer> list = customerRepo.findByCreditScoreGreaterThanEqual(score);
        return list.isEmpty()
                ? ResponseEntity.status(HttpStatus.NOT_FOUND).body("No customers found")
                : ResponseEntity.ok(list);
    }
}
