
package com.fraudshield.service.impl;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fraudshield.alert.FraudAlertService;
import com.fraudshield.entity.Account;
import com.fraudshield.entity.FraudAlert;
import com.fraudshield.entity.Transaction;
import com.fraudshield.fraud.FraudDetectionService;
import com.fraudshield.repository.AccountRepository;
import com.fraudshield.repository.TransactionRepository;
import com.fraudshield.service.TransactionService;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final FraudDetectionService fraudDetectionService;
    private final FraudAlertService fraudAlertService;

    public TransactionServiceImpl(
            TransactionRepository transactionRepository,
            AccountRepository accountRepository,
            FraudDetectionService fraudDetectionService,
            FraudAlertService fraudAlertService) {

        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.fraudDetectionService = fraudDetectionService;
        this.fraudAlertService = fraudAlertService;
    }

    @Override
    @Transactional
    public Transaction createTransaction(Transaction transaction) {

        if (transaction.getAmount() == null ||
            transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                "Transaction amount must be greater than zero");
        }

        if (transaction.getTransactionReference() == null ||
            transaction.getTransactionReference().isBlank()) {
            throw new IllegalArgumentException(
                "Transaction reference is required");
        }

        if (transactionRepository.findByTransactionReference(
                transaction.getTransactionReference()).isPresent()) {
            throw new IllegalArgumentException(
                "Transaction reference already exists");
        }

        if (transaction.getAccount() == null ||
            transaction.getAccount().getAccountId() == null) {
            throw new IllegalArgumentException("Valid account is required");
        }

        Long accountId = transaction.getAccount().getAccountId();

        Account account = accountRepository.findById(accountId)
            .orElseThrow(() -> new RuntimeException("Account not found"));

        transaction.setAccount(account);

        if (transaction.getTransactionDate() == null) {
            transaction.setTransactionDate(LocalDateTime.now());
        }

        // Fraud Detection
        String risk = fraudDetectionService.analyzeTransaction(transaction);
        transaction.setFraudRisk(risk);

        // Save Transaction
        Transaction savedTransaction = transactionRepository.save(transaction);

        // Automatically Create Fraud Alert
        if ("HIGH_RISK".equals(risk) || "MEDIUM_RISK".equals(risk)) {

            FraudAlert alert = new FraudAlert(
                savedTransaction,
                risk,
                "Suspicious transaction detected. Amount: "
                    + savedTransaction.getAmount(),
                "OPEN"
            );

            fraudAlertService.createAlert(alert);
        }

        return savedTransaction;
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public Optional<Transaction> getTransactionById(Long id) {
        return transactionRepository.findById(id);
    }

    @Override
    public Optional<Transaction> getTransactionByReference(String reference) {
        return transactionRepository.findByTransactionReference(reference);
    }

    @Override
    @Transactional
    public Transaction updateTransaction(Long id, Transaction transaction) {

        Transaction existing = transactionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Transaction not found"));

        if (transaction.getAmount() == null ||
            transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid transaction amount");
        }

        existing.setAmount(transaction.getAmount());
        existing.setTransactionType(transaction.getTransactionType());
        existing.setLocation(transaction.getLocation());
        existing.setStatus(transaction.getStatus());

        // Recalculate Fraud Risk
        String risk = fraudDetectionService.analyzeTransaction(existing);
        existing.setFraudRisk(risk);

        return transactionRepository.save(existing);
    }

    @Override
    public void deleteTransaction(Long id) {

        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("Transaction not found");
        }

        transactionRepository.deleteById(id);
    }
}
