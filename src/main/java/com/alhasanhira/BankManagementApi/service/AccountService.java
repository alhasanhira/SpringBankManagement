package com.alhasanhira.BankManagementApi.service;

import com.alhasanhira.BankManagementApi.model.BankAccount;
import com.alhasanhira.BankManagementApi.repository.Repository;
import org.springframework.stereotype.Service;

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
}