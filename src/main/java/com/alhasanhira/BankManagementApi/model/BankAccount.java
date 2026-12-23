package com.alhasanhira.BankManagementApi.model;

import com.alhasanhira.BankManagementApi.enums.TransactionType;
import com.alhasanhira.BankManagementApi.exception.InsufficientFundsException;

import java.util.ArrayList;
import java.util.List;

public abstract class BankAccount {
    private static int accountCounter = 1000;

    private final String accountNumber;
    private double balance;
    private final Customer owner;
    private final List<Transaction> transactionHistory = new ArrayList<>();

    public BankAccount(Customer owner) {
        this.owner = owner;
        accountCounter++;
        this.accountNumber = "ACC" + accountCounter;
    }

    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }
    public Customer getOwner() { return owner; }
    public abstract String getAccountType();
    public List<Transaction> getTransactionHistory() { return transactionHistory; }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add(new Transaction(TransactionType.DEPOSIT, amount, balance));
        afterDeposit(amount);
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal");
        }
        balance -= amount;
        transactionHistory.add(new Transaction(TransactionType.WITHDRAW, amount, balance));
    }

    protected void afterDeposit(double amount) {
        // hook — default does nothing; subclasses override to react to a deposit
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void applyInterest() {
        throw new UnsupportedOperationException(
                "Interest is not supported for " + getAccountType() + " accounts");
    }

    protected void recordInterest(double amount) {
        balance += amount;
        transactionHistory.add(new Transaction(TransactionType.INTEREST, amount, balance));
    }
}