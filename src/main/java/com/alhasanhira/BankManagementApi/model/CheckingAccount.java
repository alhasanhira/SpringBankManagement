package com.alhasanhira.BankManagementApi.model;

import com.alhasanhira.BankManagementApi.enums.TransactionType;
import com.alhasanhira.BankManagementApi.exception.InsufficientFundsException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;

@Entity
@DiscriminatorValue("CHECKING")
public class CheckingAccount extends BankAccount {
    @Column(name = "overdraft_limit", precision = 19, scale = 2)
    private BigDecimal overdraftLimit;

    protected CheckingAccount() { }

    public CheckingAccount(Customer owner, BigDecimal overdraftLimit) {
        super(owner);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (getBalance().subtract(amount).compareTo(overdraftLimit.negate()) < 0) {
            throw new InsufficientFundsException("Withdrawal exceeds overdraft limit");
        }
        setBalance(getBalance().subtract(amount));
        getTransactionHistory().add(new Transaction(TransactionType.WITHDRAW, amount, getBalance()));
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }
}