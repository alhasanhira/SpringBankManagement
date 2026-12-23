package com.alhasanhira.BankManagementApi.model;

import com.alhasanhira.BankManagementApi.enums.TransactionType;
import com.alhasanhira.BankManagementApi.exception.InsufficientFundsException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("CHECKING")
public class CheckingAccount extends BankAccount {
    @Column(name = "overdraft_limit")
    private double overdraftLimit;

    protected CheckingAccount() { }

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