package com.mourikacultures.mourikaproject.service.customer;

import java.util.List;

import com.mourikacultures.mourikaproject.model.customer.Customer;
import com.mourikacultures.mourikaproject.payload.CustomerDto;

public interface CustomerService {
    public CustomerDto saveCustomer(Customer customer);

    public List<CustomerDto> getAllCustomers();

    public CustomerDto getSingleCustomer(Long customerId);
}
