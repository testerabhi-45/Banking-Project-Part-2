package com.bank.account.repository;

import com.bank.account.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    // Find an account details using the unique account number
    Optional<Account> findByAccountNumber(String accountNumber);

    // Find an account details belonging to a specific username
    Optional<Account> findByUsername(String username);
}