package com.alhasanhira.BankManagementApi.dto;

import com.alhasanhira.BankManagementApi.model.BankAccount;
import com.alhasanhira.BankManagementApi.model.FixedDepositAccount;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class AccountResponse {
    private final String accountNumber;
    private final String accountType;
    private final double balance;
    private final String ownerId;
    private final String ownerName;
    private final LocalDate maturityDate;

    public AccountResponse(String accountNumber, String accountType, double balance,
                           String ownerId, String ownerName, LocalDate maturityDate) {
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.ownerId = ownerId;
        this.ownerName = ownerName;
        this.maturityDate = maturityDate;
    }

    public static AccountResponse from(BankAccount account) {
        LocalDate maturityDate = (account instanceof FixedDepositAccount fd)
                ? fd.getMaturityDate()
                : null;

        return new AccountResponse(
                account.getAccountNumber(),
                account.getAccountType(),
                account.getBalance(),
                account.getOwner().getId(),
                account.getOwner().getName(),
                maturityDate
        );
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountType() { return accountType; }
    public double getBalance() { return balance; }
    public String getOwnerId() { return ownerId; }
    public String getOwnerName() { return ownerName; }
    public LocalDate getMaturityDate() { return maturityDate; }
}