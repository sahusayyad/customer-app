package com.pubmatil.customer.service;

import com.pubmatil.customer.entity.Customer;

import java.util.List;

public interface CustomerService {

    public Customer addCustomer(Customer customer);

    public List<Customer> getAllCustomer();

    public Customer getCustomerById(Long customerId);

    public Customer updateCustomer(Customer customer);

    public void removeCustomerById(Long customerId);

    public void removeAllCustomers();
}
