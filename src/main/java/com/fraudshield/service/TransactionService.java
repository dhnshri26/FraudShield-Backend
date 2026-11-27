
package com.fraudshield.service;

import java.util.List;
import java.util.Optional;

import com.fraudshield.entity.Transaction;

public interface TransactionService {

    Transaction createTransaction(Transaction transaction);

    List<Transaction> getAllTransactions();

    Optional<Transaction> getTransactionById(Long id);

    Optional<Transaction> getTransactionByReference(String reference);

    Transaction updateTransaction(Long id, Transaction transaction);

    void deleteTransaction(Long id);
}
