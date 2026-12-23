package com.alhasanhira.BankManagementApi.dto;

import com.alhasanhira.BankManagementApi.enums.AccountType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class OpenAccountRequest {
    @NotNull(message = "Customer ID is required")
    private Long customerId;

    @NotNull(message = "Account type is required")
    private AccountType type;

    @FutureOrPresent(message = "Maturity date cannot be in the past")
    private LocalDate maturityDate;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public AccountType getType() { return type; }
    public void setType(AccountType type) { this.type = type; }
    public LocalDate getMaturityDate() { return maturityDate; }
    public void setMaturityDate(LocalDate maturityDate) { this.maturityDate = maturityDate; }
}