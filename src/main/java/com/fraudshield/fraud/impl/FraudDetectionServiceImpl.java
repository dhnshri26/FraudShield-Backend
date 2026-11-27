
package com.fraudshield.fraud.impl;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.fraudshield.entity.Transaction;
import com.fraudshield.fraud.FraudDetectionService;
import com.fraudshield.repository.TransactionRepository;

@Service
public class FraudDetectionServiceImpl
        implements FraudDetectionService {

    private final TransactionRepository transactionRepository;

    public FraudDetectionServiceImpl(
            TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public String analyzeTransaction(Transaction transaction) {

        if (transaction.getAmount() == null) {
            return "INVALID_TRANSACTION";
        }

        // Rule 1: High transaction amount
        if (transaction.getAmount().doubleValue() > 50000) {
            return "HIGH_RISK";
        }

        // Rule 2: Medium transaction amount
        if (transaction.getAmount().doubleValue() > 25000) {
            return "MEDIUM_RISK";
        }

        // Rule 3: Rapid transactions within 2 minutes
        if (transaction.getAccount() != null &&
            transaction.getAccount().getAccountId() != null) {

            LocalDateTime twoMinutesAgo =
                    LocalDateTime.now().minusMinutes(2);

            long recentTransactions =
                    transactionRepository
                    .countByAccount_AccountIdAndTransactionDateAfter(
                            transaction.getAccount().getAccountId(),
                            twoMinutesAgo);

            if (recentTransactions >= 2) {
                return "HIGH_RISK";
            }
        }

        // Rule 4: Unusual transaction location
        if (transaction.getAccount() != null &&
            transaction.getAccount().getAccountId() != null &&
            transaction.getLocation() != null &&
            !transaction.getLocation().isBlank()) {

            long previousLocationCount =
                    transactionRepository
                    .findByAccount_AccountIdAndLocationIgnoreCase(
                            transaction.getAccount().getAccountId(),
                            transaction.getLocation())
                    .size();

            if (previousLocationCount == 0) {
                return "MEDIUM_RISK";
            }
        }

        // Rule 5: Repeated failed transactions within 5 minutes
        if (transaction.getAccount() != null &&
            transaction.getAccount().getAccountId() != null) {

            LocalDateTime fiveMinutesAgo =
                    LocalDateTime.now().minusMinutes(5);

            long failedTransactions =
                    transactionRepository
                    .countByAccount_AccountIdAndStatusAndTransactionDateAfter(
                            transaction.getAccount().getAccountId(),
                            "FAILED",
                            fiveMinutesAgo);

            if (failedTransactions >= 3) {
                return "HIGH_RISK";
            }
        }

        return "LOW_RISK";
    }
}
