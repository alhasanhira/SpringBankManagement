package com.alhasanhira.BankManagementApi.controller;

import com.alhasanhira.BankManagementApi.dto.AccountResponse;
import com.alhasanhira.BankManagementApi.dto.OpenAccountRequest;
import com.alhasanhira.BankManagementApi.dto.TransactionResponse;
import com.alhasanhira.BankManagementApi.model.BankAccount;
import com.alhasanhira.BankManagementApi.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountResponse openAccount(@Valid @RequestBody OpenAccountRequest request) {
        BankAccount account = accountService.openAccount(request.getCustomerId(), request.getType(), request.getMaturityDate());
        return AccountResponse.from(account);
    }

    @GetMapping
    public List<AccountResponse> getAccounts(@RequestParam(required = false) String customerId) {
        Collection<BankAccount> accounts = (customerId == null)
                ? accountService.getAllAccounts()
                : accountService.getAccountsByCustomer(customerId);

        return accounts.stream()
                .map(AccountResponse::from)
                .toList();
    }

    @GetMapping("/{accountNumber}")
    public AccountResponse getAccount(@PathVariable String accountNumber) {
        return AccountResponse.from(accountService.findAccount(accountNumber));
    }

    @PostMapping("/{accountNumber}/interest")
    public TransactionResponse applyInterest(@PathVariable String accountNumber) {
        return TransactionResponse.from(accountService.applyInterest(accountNumber));
    }
}