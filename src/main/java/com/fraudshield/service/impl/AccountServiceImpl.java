
package com.fraudshield.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fraudshield.entity.Account;
import com.fraudshield.entity.Customer;
import com.fraudshield.repository.AccountRepository;
import com.fraudshield.repository.CustomerRepository;
import com.fraudshield.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;

    public AccountServiceImpl(AccountRepository accountRepository,
                              CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public Account createAccount(Account account) {

        if (account.getBalance() == null ||
            account.getBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Invalid account balance");
        }

        if (account.getAccountNumber() == null ||
            account.getAccountNumber().isBlank()) {
            throw new IllegalArgumentException("Account number is required");
        }

        if (accountRepository.findByAccountNumber(
                account.getAccountNumber()).isPresent()) {
            throw new IllegalArgumentException("Account already exists");
        }

        Long customerId = account.getCustomer().getCustomerId();

        Customer customer = customerRepository.findById(customerId)
            .orElseThrow(() -> new RuntimeException("Customer not found"));

        account.setCustomer(customer);

        return accountRepository.save(account);
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Optional<Account> getAccountById(Long id) {
        return accountRepository.findById(id);
    }

    @Override
    public Optional<Account> getAccountByNumber(String accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    @Override
    public Account updateAccount(Long id, Account account) {

        Account existing = accountRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Account not found"));

        existing.setAccountType(account.getAccountType());
        existing.setBalance(account.getBalance());
        existing.setStatus(account.getStatus());

        return accountRepository.save(existing);
    }

    @Override
    public void deleteAccount(Long id) {

        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Account not found");
        }

        accountRepository.deleteById(id);
    }
}
