package com.alhasanhira.BankManagementApi.service;

import com.alhasanhira.BankManagementApi.exception.CustomerNotFoundException;
import com.alhasanhira.BankManagementApi.model.Customer;
import com.alhasanhira.BankManagementApi.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer registerCustomer(String name, String email, String phone, String address) {
        return customerRepository.save(new Customer(name, email, phone, address));
    }

    public Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}