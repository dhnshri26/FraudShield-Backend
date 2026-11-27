
package com.fraudshield.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fraudshield.entity.Account;
import com.fraudshield.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "*")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Create single account
    @PostMapping
    public ResponseEntity<Account> createAccount(
            @RequestBody Account account) {

        Account savedAccount =
                accountService.createAccount(account);

        return new ResponseEntity<>(
                savedAccount, HttpStatus.CREATED);
    }

    // Create multiple accounts
    @PostMapping("/bulk")
    public ResponseEntity<List<Account>> createAccounts(
            @RequestBody List<Account> accounts) {

        List<Account> savedAccounts = new ArrayList<>();

        for (Account account : accounts) {
            savedAccounts.add(
                    accountService.createAccount(account));
        }

        return new ResponseEntity<>(
                savedAccounts, HttpStatus.CREATED);
    }

    // Get all accounts
    @GetMapping
    public ResponseEntity<List<Account>> getAllAccounts() {
        return ResponseEntity.ok(
                accountService.getAllAccounts());
    }

    // Get account by ID
    @GetMapping("/{id}")
    public ResponseEntity<Account> getAccountById(
            @PathVariable Long id) {

        return accountService.getAccountById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get account by account number
    @GetMapping("/number/{accountNumber}")
    public ResponseEntity<Account> getAccountByNumber(
            @PathVariable String accountNumber) {

        return accountService.getAccountByNumber(accountNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update account
    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(
            @PathVariable Long id,
            @RequestBody Account account) {

        return ResponseEntity.ok(
                accountService.updateAccount(id, account));
    }

    // Delete account
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(
            @PathVariable Long id) {

        accountService.deleteAccount(id);

        return ResponseEntity.noContent().build();
    }
}
