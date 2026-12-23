package com.alhasanhira.BankManagementApi.dto;

import com.alhasanhira.BankManagementApi.enums.TransactionType;
import com.alhasanhira.BankManagementApi.model.Transaction;

import java.time.LocalDateTime;

public class TransactionResponse {
    private final TransactionType type;
    private final double amount;
    private final LocalDateTime timestamp;
    private final double balanceAfter;

    public TransactionResponse(TransactionType type, double amount,
                               LocalDateTime timestamp, double balanceAfter) {
        this.type = type;
        this.amount = amount;
        this.timestamp = timestamp;
        this.balanceAfter = balanceAfter;
    }

    public static TransactionResponse from(Transaction transaction) {
        return new TransactionResponse(
                transaction.getType(),
                transaction.getAmount(),
                transaction.getTimestamp(),
                transaction.getBalanceAfter()
        );
    }

    public TransactionType getType() { return type; }
    public double getAmount() { return amount; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public double getBalanceAfter() { return balanceAfter; }
}