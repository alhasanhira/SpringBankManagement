package com.alhasanhira.BankManagementApi.dto;

import com.alhasanhira.BankManagementApi.enums.AccountType;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class OpenAccountRequest {
    @NotBlank(message = "Customer ID is required")
    private String customerId;

    @NotNull(message = "Account type is required")
    private AccountType type;

    @FutureOrPresent(message = "Maturity date cannot be in the past")
    private LocalDate maturityDate;

    public LocalDate getMaturityDate() { return maturityDate; }
    public void setMaturityDate(LocalDate maturityDate) { this.maturityDate = maturityDate; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public AccountType getType() { return type; }
    public void setType(AccountType type) { this.type = type; }
}