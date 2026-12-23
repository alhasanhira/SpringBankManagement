package com.alhasanhira.BankManagementApi.service;

import com.alhasanhira.BankManagementApi.enums.AccountType;
import com.alhasanhira.BankManagementApi.model.*;
import com.alhasanhira.BankManagementApi.repository.Repository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collection;

@Service
public class AccountService {
    private final Repository<BankAccount, String> accountRepository = new Repository<>();
    private final CustomerService customerService;

    public AccountService(CustomerService customerService) {
        this.customerService = customerService;
    }

    public BankAccount findAccount(String accountNumber) {
        return accountRepository.findById(accountNumber);
    }

    public Collection<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }

    public BankAccount openAccount(String customerId, AccountType type) {
        Customer customer = customerService.findCustomer(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found: " + customerId);
        }

        BankAccount account = switch (type) {
            case SAVINGS -> new SavingsAccount(customer, 0.03);
            case CHECKING -> new CheckingAccount(customer, 100);
            case FIXED_DEPOSIT -> new FixedDepositAccount(customer, 0.05, LocalDate.now().plusYears(1));
        };

        customer.addAccount(account);
        accountRepository.save(account.getAccountNumber(), account);
        return account;
    }

    public Collection<BankAccount> getAccountsByCustomer(String customerId) {
        Customer customer = customerService.findCustomer(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found: " + customerId);
        }
        return customer.getAccounts();
    }
}