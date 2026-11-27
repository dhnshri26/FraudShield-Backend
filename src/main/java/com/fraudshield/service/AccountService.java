
package com.fraudshield.service;

import java.util.List;
import java.util.Optional;

import com.fraudshield.entity.Account;

public interface AccountService {

    Account createAccount(Account account);

    List<Account> getAllAccounts();

    Optional<Account> getAccountById(Long id);

    Optional<Account> getAccountByNumber(String accountNumber);

    Account updateAccount(Long id, Account account);

    void deleteAccount(Long id);
}
