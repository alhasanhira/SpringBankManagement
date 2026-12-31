package com.alhasanhira.BankManagementApi.model;

import com.alhasanhira.BankManagementApi.enums.TransactionType;
import com.alhasanhira.BankManagementApi.exception.InsufficientFundsException;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Entity
@Table(name = "accounts")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "account_type")
public abstract class BankAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number", nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal balance = BigDecimal.ZERO;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer owner;

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "account_id")
    private List<Transaction> transactionHistory = new ArrayList<>();

    @Column(name = "last_interest_date")
    private LocalDate lastInterestDate;

    protected BankAccount() { }

    public BankAccount(Customer owner) {
        this.owner = owner;
        this.accountNumber = "ACC" + ThreadLocalRandom.current().nextLong(1_000_000_000L, 10_000_000_000L);
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
        transactionHistory.add(new Transaction(TransactionType.DEPOSIT, amount, balance));
        afterDeposit(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(balance) > 0) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal");
        }
        balance = balance.subtract(amount);
        transactionHistory.add(new Transaction(TransactionType.WITHDRAW, amount, balance));
    }

    public void applyInterest() {
        throw new UnsupportedOperationException(
                "Interest is not supported for " + getAccountType() + " accounts");
    }

    public boolean isInterestDue() {
        return false;
    }

    protected void recordInterest(BigDecimal amount) {
        balance = balance.add(amount);
        transactionHistory.add(new Transaction(TransactionType.INTEREST, amount, balance));
        lastInterestDate = LocalDate.now();
    }

    protected void afterDeposit(BigDecimal amount) {
        // hook: subclasses can react to a deposit
    }

    protected void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public abstract String getAccountType();

    public Long getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public BigDecimal getBalance() { return balance; }
    public Customer getOwner() { return owner; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }
    public LocalDate getLastInterestDate() { return lastInterestDate; }
}