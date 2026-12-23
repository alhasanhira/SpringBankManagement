package com.alhasanhira.BankManagementApi.repository;

import com.alhasanhira.BankManagementApi.model.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<BankAccount, Long> {
    Optional<BankAccount> findByAccountNumber(String accountNumber);

    List<BankAccount> findByOwnerId(Long customerId);
}