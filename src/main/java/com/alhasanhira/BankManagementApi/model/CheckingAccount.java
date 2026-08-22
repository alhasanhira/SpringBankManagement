package com.alhasanhira.BankManagementApi.model;

import com.alhasanhira.BankManagementApi.enums.TransactionType;
import com.alhasanhira.BankManagementApi.exception.InsufficientFundsException;

public class CheckingAccount extends BankAccount {
    private final double overdraftLimit;

    public CheckingAccount(Customer owner, double overdraftLimit) {
        super(owner);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientFundsException("Withdrawal exceeds overdraft limit");
        }
        setBalance(getBalance() - amount);
        getTransactionHistory().add(new Transaction(TransactionType.WITHDRAW, amount, getBalance()));
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }
}