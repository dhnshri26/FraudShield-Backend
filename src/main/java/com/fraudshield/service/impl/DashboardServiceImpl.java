
package com.fraudshield.service.impl;

import org.springframework.stereotype.Service;

import com.fraudshield.dto.DashboardResponse;
import com.fraudshield.repository.CustomerRepository;
import com.fraudshield.repository.AccountRepository;
import com.fraudshield.repository.TransactionRepository;
import com.fraudshield.repository.FraudAlertRepository;
import com.fraudshield.service.DashboardService;

@Service
public class DashboardServiceImpl implements DashboardService {

    private final CustomerRepository customerRepository;
    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final FraudAlertRepository fraudAlertRepository;

    public DashboardServiceImpl(
            CustomerRepository customerRepository,
            AccountRepository accountRepository,
            TransactionRepository transactionRepository,
            FraudAlertRepository fraudAlertRepository) {

        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
        this.fraudAlertRepository = fraudAlertRepository;
    }

    @Override
    public DashboardResponse getDashboardStatistics() {

        long totalCustomers = customerRepository.count();
        long totalAccounts = accountRepository.count();
        long totalTransactions = transactionRepository.count();
        long totalFraudAlerts = fraudAlertRepository.count();

        long highRisk = transactionRepository.countByFraudRisk("HIGH_RISK");
        long mediumRisk = transactionRepository.countByFraudRisk("MEDIUM_RISK");
        long lowRisk = transactionRepository.countByFraudRisk("LOW_RISK");

        long successful = transactionRepository.countByStatus("SUCCESS");
        long failed = transactionRepository.countByStatus("FAILED");

        return new DashboardResponse(
                totalCustomers,
                totalAccounts,
                totalTransactions,
                totalFraudAlerts,
                highRisk,
                mediumRisk,
                lowRisk,
                successful,
                failed
        );
    }
}
