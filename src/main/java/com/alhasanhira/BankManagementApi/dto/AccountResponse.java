package com.alhasanhira.BankManagementApi.dto;

import com.alhasanhira.BankManagementApi.model.BankAccount;

public class AccountResponse {
    private final String accountNumber;
    private final String accountType;
    private final double balance;
    private final String ownerId;
    private final String ownerName;

    public AccountResponse(String accountNumber, String accountType, double balance,
                           String ownerId, String ownerName) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.ownerId = ownerId;
        this.ownerName = ownerName;
    }

    public static AccountResponse from(BankAccount account) {
        return new AccountResponse(
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getOwner().getId(),
                account.getOwner().getName()
        );
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public String getOwnerId() { return ownerId; }
    public String getOwnerName() { return ownerName; }
}