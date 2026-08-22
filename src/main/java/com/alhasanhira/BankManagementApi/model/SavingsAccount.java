package com.alhasanhira.BankManagementApi.model;

public class SavingsAccount extends BankAccount {
    private final double interestRate;

    public SavingsAccount(Customer owner, double interestRate) {
        super(owner);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = getBalance() * interestRate;
        deposit(interest);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}