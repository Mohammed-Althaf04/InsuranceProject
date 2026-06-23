package com.insuranc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insuranc.entity.Customer;
import com.insuranc.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public Customer addCustomer(@jakarta.validation.Valid @RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
        
    }
    @GetMapping("/{custId}")
    public Customer getCustomerById(@PathVariable String custId) {
        return customerService.getCustomerById(custId);
    }
    @GetMapping("/name/{firstName}")
    public List<Customer> getCustomerByFirstName(@PathVariable String firstName) {
        return customerService.getCustomerByFirstName(firstName);
    
    }
}