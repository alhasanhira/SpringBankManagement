package com.alhasanhira.BankManagementApi.model;

import com.alhasanhira.BankManagementApi.exception.AccountLockedException;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Entity
@DiscriminatorValue("FIXED_DEPOSIT")
public class FixedDepositAccount extends BankAccount {
    @Column(name = "deposit_interest_rate", precision = 7, scale = 4)
    private BigDecimal interestRate;

    @Column(name = "maturity_date")
    private LocalDate maturityDate;

    protected FixedDepositAccount() { }

    public FixedDepositAccount(Customer owner, BigDecimal interestRate, LocalDate maturityDate) {
        super(owner);
        this.interestRate = interestRate;
        this.maturityDate = maturityDate;
    }

    @Override
    public void withdraw(BigDecimal amount) {
        if (LocalDate.now().isBefore(maturityDate)) {
            throw new AccountLockedException("Account is locked until maturity: " + maturityDate);
        }
        super.withdraw(amount);
    }

    @Override
    public boolean isInterestDue() {
        return !LocalDate.now().isBefore(maturityDate) && getLastInterestDate() == null;
    }

    @Override
    public void applyInterest() {
        if (LocalDate.now().isBefore(maturityDate)) {
            throw new AccountLockedException("Interest is paid at maturity: " + maturityDate);
        }
        if (getLastInterestDate() != null) {
            throw new IllegalStateException("Maturity interest was already paid");
        }
        recordInterest(getBalance().multiply(interestRate).setScale(2, RoundingMode.HALF_EVEN));
    }

    public LocalDate getMaturityDate() { return maturityDate; }

    @Override
    public String getAccountType() {
        return "Fixed Deposit";
    }
}