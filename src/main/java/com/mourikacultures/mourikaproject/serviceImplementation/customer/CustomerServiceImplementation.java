package com.mourikacultures.mourikaproject.serviceImplementation.customer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mourikacultures.mourikaproject.exceptions.customer.CustomerAlreadyExistsException;
import com.mourikacultures.mourikaproject.model.customer.Customer;
import com.mourikacultures.mourikaproject.repository.customer.CustomerRepository;
import com.mourikacultures.mourikaproject.service.customer.CustomerService;

@Service
public class CustomerServiceImplementation implements CustomerService{
    
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer saveCustomer(Customer customer) {
        if (customerRepository.findByEmail(customer.getEmail()).isPresent()) {
            throw new CustomerAlreadyExistsException("Email already registered: " + customer.getEmail());
        }

        // Check if phone number already exists
        if (customerRepository.findByPhoneNumber(customer.getPhoneNumber()).isPresent()) {
            throw new CustomerAlreadyExistsException("Phone number already registered: " + customer.getPhoneNumber());
        }
       return customerRepository.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        List<Customer> customers=customerRepository.findAll();
        return customers;
    }
    
}
