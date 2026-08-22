package com.alhasanhira.BankManagementApi.controller;

import com.alhasanhira.BankManagementApi.dto.CustomerRegistrationRequest;
import com.alhasanhira.BankManagementApi.dto.CustomerResponse;
import com.alhasanhira.BankManagementApi.model.Customer;
import com.alhasanhira.BankManagementApi.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerResponse registerCustomer(@Valid @RequestBody CustomerRegistrationRequest request) {
        Customer customer = customerService.registerCustomer(
                request.getName(),
                request.getEmail(),
                request.getPhone(),
                request.getAddress()
        );

        return CustomerResponse.from(customer);
    }

    @GetMapping
    public Collection<CustomerResponse> getAllCustomers() {
        return customerService.getAllCustomers().stream()
                .map(CustomerResponse::from)
                .toList();
    }

    @GetMapping("/{customerId}")
    public CustomerResponse getCustomer(@PathVariable String customerId) {
        return CustomerResponse.from(customerService.findCustomer(customerId));
    }
}