package com.alhasanhira.BankManagementApi.controller;

import com.alhasanhira.BankManagementApi.dto.TransactionRequest;
import com.alhasanhira.BankManagementApi.dto.TransactionResponse;
import com.alhasanhira.BankManagementApi.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts/{accountNumber}/transactions")
public class TransactionController {
    private final AccountService accountService;

    public TransactionController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public TransactionResponse createTransaction(@PathVariable String accountNumber,
                                                 @Valid @RequestBody TransactionRequest request) {
        return TransactionResponse.from(
                accountService.applyTransaction(accountNumber, request.getType(), request.getAmount()));
    }

    @GetMapping
    public List<TransactionResponse> getTransactions(@PathVariable String accountNumber) {
        return accountService.getTransactions(accountNumber).stream()
                .map(TransactionResponse::from)
                .toList();
    }
}