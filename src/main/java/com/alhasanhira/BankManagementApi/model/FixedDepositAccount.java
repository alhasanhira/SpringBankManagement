package com.alhasanhira.BankManagementApi.model;

import com.alhasanhira.BankManagementApi.exception.AccountLockedException;

import java.time.LocalDate;

public class FixedDepositAccount extends BankAccount {
    private final double interestRate;
    private final LocalDate maturityDate;

    public FixedDepositAccount(Customer owner, double interestRate, LocalDate maturityDate) {
        super(owner);
        this.interestRate = interestRate;
        this.maturityDate = maturityDate;
    }

    @Override
    public void withdraw(double amount) {
        if (LocalDate.now().isBefore(maturityDate)) {
            throw new AccountLockedException("Account is locked until maturity: " + maturityDate);
        }
        super.withdraw(amount);
    }

    @Override
    public void applyInterest() {
        if (LocalDate.now().isBefore(maturityDate)) {
            throw new AccountLockedException("Interest is paid at maturity: " + maturityDate);
        }
        recordInterest(getBalance() * interestRate);
    }

    @Override
    public String getAccountType() {
        return "Fixed Deposit";
    }
    public LocalDate getMaturityDate() { return maturityDate; }
}