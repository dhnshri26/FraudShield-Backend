
package com.fraudshield.repository;

import java.util.Optional;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.fraudshield.entity.Transaction;

@Repository
public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    Optional<Transaction> findByTransactionReference(
            String transactionReference);
    long countByAccount_AccountIdAndTransactionDateAfter(Long accountId, LocalDateTime time);
    List<Transaction> findByAccount_AccountIdAndLocationIgnoreCase(
            Long accountId,
            String location);

    long countByAccount_AccountIdAndStatusAndTransactionDateAfter(
            Long accountId,
            String status,
            LocalDateTime time);
    
    long countByFraudRisk(String fraudRisk);

    long countByStatus(String status);
}
