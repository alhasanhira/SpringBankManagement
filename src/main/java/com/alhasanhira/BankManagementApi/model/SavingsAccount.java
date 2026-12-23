package com.alhasanhira.BankManagementApi.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SAVINGS")
public class SavingsAccount extends BankAccount {
    @Column(name = "interest_rate")
    private double interestRate;

    protected SavingsAccount() { }

    public SavingsAccount(Customer owner, double interestRate) {
        super(owner);
        this.interestRate = interestRate;
    }

    @Override
    public void applyInterest() {
        recordInterest(getBalance() * interestRate);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}