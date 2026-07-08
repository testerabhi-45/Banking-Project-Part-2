package com.bank.account.controller;

import com.bank.account.model.Account;
import com.bank.account.repository.AccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.Random;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

    private final AccountRepository accountRepository;

    public AccountController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // 1. CREATE ACCOUNT ENDPOINT
    @PostMapping("/create")
    public ResponseEntity<?> createAccount(@RequestBody Account account) {
        // Auto-generate a random 10-digit account number for simulation
        String generatedAccNum = String.valueOf(1000000000L + new Random().nextInt(900000000));
        account.setAccountNumber(generatedAccNum);

        // Ensure starting balance is set
        if (account.getBalance() == null) {
            account.setBalance(0.0);
        }

        Account savedAccount = accountRepository.save(account);
        return ResponseEntity.ok(savedAccount);
    }

    // 2. GET ACCOUNT DETAILS BY ACCOUNT NUMBER
    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getAccountByNumber(@PathVariable String accountNumber) {
        Optional<Account> accountOpt = accountRepository.findByAccountNumber(accountNumber);
        if (accountOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Error: Account number not found!");
        }
        return ResponseEntity.ok(accountOpt.get());
    }

    // 3. UPDATE ACCOUNT BALANCE (Used internally by Transaction Service later)
    @PutMapping("/{accountNumber}/update-balance")
    public ResponseEntity<?> updateBalance(@PathVariable String accountNumber, @RequestParam Double amount) {
        Optional<Account> accountOpt = accountRepository.findByAccountNumber(accountNumber);
        if (accountOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Error: Account not found!");
        }

        Account account = accountOpt.get();
        account.setBalance(amount);
        accountRepository.save(account);
        return ResponseEntity.ok("Balance updated successfully!");
    }
}