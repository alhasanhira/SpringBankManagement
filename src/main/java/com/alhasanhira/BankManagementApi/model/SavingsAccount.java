package com.alhasanhira.BankManagementApi.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;

@Entity
@DiscriminatorValue("SAVINGS")
public class SavingsAccount extends BankAccount {
    @Column(name = "interest_rate", precision = 7, scale = 4)
    private BigDecimal interestRate;

    protected SavingsAccount() { }

    public SavingsAccount(Customer owner, BigDecimal interestRate) {
        super(owner);
        this.interestRate = interestRate;
    }

    @Override
    public boolean isInterestDue() {
        LocalDate last = getLastInterestDate();
        return last == null || !YearMonth.from(last).equals(YearMonth.now());
    }

    @Override
    public void applyInterest() {
        if (!isInterestDue()) {
            throw new IllegalStateException("Interest was already paid this month");
        }
        recordInterest(getBalance().multiply(interestRate).setScale(2, RoundingMode.HALF_EVEN));
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}