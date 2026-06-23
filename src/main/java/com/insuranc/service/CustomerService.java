package com.insuranc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insuranc.entity.Customer;
import com.insuranc.repository.CustomerRepository;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    public Customer saveCustomer(Customer customer) {
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
        
        
    }
    public Customer getCustomerById(String custId) {
        return customerRepository.findById(custId)
                .orElseThrow(() -> new com.insuranc.exception.ResourceNotFoundException(
                        "Customer not found with ID: " + custId));
    }
    public List<Customer> getCustomerByFirstName(String firstName) {
        return customerRepository.findCustomerByFirstName(firstName);
    }
}