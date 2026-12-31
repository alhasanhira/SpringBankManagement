package com.alhasanhira.BankManagementApi.service;

import com.alhasanhira.BankManagementApi.enums.AccountType;
import com.alhasanhira.BankManagementApi.enums.TransactionType;
import com.alhasanhira.BankManagementApi.exception.AccountNotFoundException;
import com.alhasanhira.BankManagementApi.model.*;
import com.alhasanhira.BankManagementApi.repository.AccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final CustomerService customerService;

    public AccountService(AccountRepository accountRepository, CustomerService customerService) {
        this.accountRepository = accountRepository;
        this.customerService = customerService;
    }

    public BankAccount findAccount(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));
    }

    public List<BankAccount> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Transactional
    public BankAccount openAccount(Long customerId, AccountType type, LocalDate maturityDate) {
        Customer customer = customerService.findCustomer(customerId);

        BankAccount account = switch (type) {
            case SAVINGS -> new SavingsAccount(customer, new BigDecimal("0.03"));
            case CHECKING -> new CheckingAccount(customer, new BigDecimal("100"));
            case FIXED_DEPOSIT -> new FixedDepositAccount(customer, new BigDecimal("0.05"),
                    maturityDate != null ? maturityDate : LocalDate.now().plusYears(1));
        };

        return accountRepository.save(account);
    }

    public List<BankAccount> getAccountsByCustomer(Long customerId) {
        customerService.findCustomer(customerId);   // 404 if the customer doesn't exist
        return accountRepository.findByOwnerId(customerId);
    }

    @Transactional
    public Transaction applyTransaction(String accountNumber, TransactionType type, BigDecimal amount) {
        BankAccount account = findAccount(accountNumber);

        switch (type) {
            case DEPOSIT -> account.deposit(amount);
            case WITHDRAW -> account.withdraw(amount);
            case INTEREST -> throw new IllegalArgumentException("Interest cannot be added manually");
        }

        return lastTransaction(account);
    }

    public List<Transaction> getTransactions(String accountNumber) {
        return findAccount(accountNumber).getTransactionHistory();
    }

    @Transactional
    public int applyDueInterest() {
        int credited = 0;
        for (BankAccount account : accountRepository.findAll()) {
            if (account.isInterestDue()) {
                account.applyInterest();
                credited++;
            }
        }
        return credited;
    }

    private Transaction lastTransaction(BankAccount account) {
        List<Transaction> history = account.getTransactionHistory();
        return history.get(history.size() - 1);
    }
}