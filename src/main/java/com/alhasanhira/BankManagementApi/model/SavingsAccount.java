package com.alhasanhira.BankManagementApi.model;

public class SavingsAccount extends BankAccount {
    private final double interestRate;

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