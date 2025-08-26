package com.mourikacultures.mourikaproject.serviceImplementation.customer;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mourikacultures.mourikaproject.exceptions.customer.CustomerAlreadyExistsException;
import com.mourikacultures.mourikaproject.exceptions.customer.CustomerNotFoundException;
import com.mourikacultures.mourikaproject.model.customer.Customer;
import com.mourikacultures.mourikaproject.payload.CustomerDto;
import com.mourikacultures.mourikaproject.repository.customer.CustomerRepository;
import com.mourikacultures.mourikaproject.service.customer.CustomerService;


@Service
public class CustomerServiceImplementation implements CustomerService{
    
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CustomerDto saveCustomer(Customer customer) {
        if (customerRepository.findByEmail(customer.getEmail()).isPresent()) {
            throw new CustomerAlreadyExistsException("Email already registered: " + customer.getEmail());
        }
        // Check if phone number already exists
        if (customerRepository.findByPhoneNumber(customer.getPhoneNumber()).isPresent()) {
            throw new CustomerAlreadyExistsException("Phone number already registered: " + customer.getPhoneNumber());
        }
        Customer newCustomer = customerRepository.save(customer);
       return modelMapper.map(newCustomer,CustomerDto.class);
    }

    @Override
    public List<CustomerDto> getAllCustomers() {
        List<Customer> customers=customerRepository.findAll();
        return customers.stream().map(
            customer -> modelMapper.map(customer,CustomerDto.class)
        ).collect(Collectors.toList());
    }

    @Override
    public CustomerDto getSingleCustomer(Long customerId) {
        Customer customer=customerRepository.findById(customerId)
                          .orElseThrow(() -> new CustomerNotFoundException("Customer not found with ID: " + customerId));
        return modelMapper.map(customer,CustomerDto.class);
    }
    
}
