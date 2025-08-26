package com.pubmatil.customer.serviceImpl;

import com.pubmatil.customer.entity.Customer;
import com.pubmatil.customer.repository.CustomerRepo;
import com.pubmatil.customer.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceIml implements CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    @Override
    public Customer addCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    @Override
    public List<Customer> getAllCustomer() {
        return customerRepo.findAll();
    }

    @Override
    public Customer getCustomerById(Long customerId) {
        return customerRepo.findById(customerId).get();
    }

    @Override
    public Customer updateCustomer(Customer customer) {
        return customerRepo.save(customer);
    }

    @Override
    public void removeCustomerById(Long customerId) {
        customerRepo.deleteById(customerId);
    }

    @Override
    public void removeAllCustomers() {
        customerRepo.deleteAll();
    }
}
