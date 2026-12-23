package com.alhasanhira.BankManagementApi.service;

import com.alhasanhira.BankManagementApi.exception.CustomerNotFoundException;
import com.alhasanhira.BankManagementApi.model.Customer;
import com.alhasanhira.BankManagementApi.repository.Repository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class CustomerService {
    private final Repository<Customer, String> customerRepository = new Repository<>();

    public Customer registerCustomer(String name, String email, String phone, String address) {
        Customer customer = new Customer(name, email, phone, address);
        customerRepository.save(customer.getId(), customer);
        return customer;
    }

    public Collection<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer findCustomer(String customerId) {
        Customer customer = customerRepository.findById(customerId);
        if (customer == null) {
            throw new CustomerNotFoundException(customerId);
        }
        return customer;
    }
}