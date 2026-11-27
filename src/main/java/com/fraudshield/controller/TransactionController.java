
package com.fraudshield.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fraudshield.dto.TransactionRequest;
import com.fraudshield.entity.Account;
import com.fraudshield.entity.Transaction;
import com.fraudshield.repository.AccountRepository;
import com.fraudshield.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService transactionService;
    private final AccountRepository accountRepository;

    public TransactionController(
            TransactionService transactionService,
            AccountRepository accountRepository) {

        this.transactionService = transactionService;
        this.accountRepository = accountRepository;
    }

    // Create single transaction
    @PostMapping
    public ResponseEntity<Transaction> createTransaction(
            @Valid @RequestBody TransactionRequest request) {

        Transaction savedTransaction = saveTransaction(request);

        return new ResponseEntity<>(
                savedTransaction, HttpStatus.CREATED);
    }

    // Create multiple transactions
    @PostMapping("/bulk")
    public ResponseEntity<List<Transaction>> createTransactions(
            @RequestBody List<@Valid TransactionRequest> requests) {

        List<Transaction> savedTransactions = new ArrayList<>();

        for (TransactionRequest request : requests) {
            savedTransactions.add(saveTransaction(request));
        }

        return new ResponseEntity<>(
                savedTransactions, HttpStatus.CREATED);
    }

    // Common method to save transaction
    private Transaction saveTransaction(TransactionRequest request) {

        Account account = accountRepository
                .findById(request.getAccountId())
                .orElseThrow(() ->
                    new IllegalArgumentException("Account not found"));

        Transaction transaction = new Transaction();

        transaction.setTransactionReference(
                request.getTransactionReference());

        transaction.setAmount(request.getAmount());

        transaction.setTransactionType(
                request.getTransactionType());

        transaction.setLocation(request.getLocation());

        transaction.setStatus(request.getStatus());

        transaction.setAccount(account);

        return transactionService.createTransaction(transaction);
    }

    // Get all transactions
    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(
                transactionService.getAllTransactions());
    }

    // Get transaction by ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(
            @PathVariable Long id) {

        return transactionService.getTransactionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get transaction by reference
    @GetMapping("/reference/{reference}")
    public ResponseEntity<Transaction> getTransactionByReference(
            @PathVariable String reference) {

        return transactionService.getTransactionByReference(reference)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update transaction
    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateTransaction(
            @PathVariable Long id,
            @RequestBody Transaction transaction) {

        return ResponseEntity.ok(
                transactionService.updateTransaction(id, transaction));
    }

    // Delete transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable Long id) {

        transactionService.deleteTransaction(id);

        return ResponseEntity.noContent().build();
    }
}
