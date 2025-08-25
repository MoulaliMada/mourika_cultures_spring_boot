package com.mourikacultures.mourikaproject.service.customer;

import com.mourikacultures.mourikaproject.model.customer.Customer;
import java.util.*;

public interface CustomerService {
    public Customer saveCustomer(Customer customer);

    public List<Customer> getAllCustomers();
}
