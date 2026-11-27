
package com.fraudshield.dto;

public class DashboardResponse {

    private long totalCustomers;
    private long totalAccounts;
    private long totalTransactions;
    private long totalFraudAlerts;
    private long highRiskTransactions;
    private long mediumRiskTransactions;
    private long lowRiskTransactions;
    private long successfulTransactions;
    private long failedTransactions;

    public DashboardResponse() {
    }

    public DashboardResponse(
            long totalCustomers,
            long totalAccounts,
            long totalTransactions,
            long totalFraudAlerts,
            long highRiskTransactions,
            long mediumRiskTransactions,
            long lowRiskTransactions,
            long successfulTransactions,
            long failedTransactions) {

        this.totalCustomers = totalCustomers;
        this.totalAccounts = totalAccounts;
        this.totalTransactions = totalTransactions;
        this.totalFraudAlerts = totalFraudAlerts;
        this.highRiskTransactions = highRiskTransactions;
        this.mediumRiskTransactions = mediumRiskTransactions;
        this.lowRiskTransactions = lowRiskTransactions;
        this.successfulTransactions = successfulTransactions;
        this.failedTransactions = failedTransactions;
    }

    public long getTotalCustomers() {
        return totalCustomers;
    }

    public long getTotalAccounts() {
        return totalAccounts;
    }

    public long getTotalTransactions() {
        return totalTransactions;
    }

    public long getTotalFraudAlerts() {
        return totalFraudAlerts;
    }

    public long getHighRiskTransactions() {
        return highRiskTransactions;
    }

    public long getMediumRiskTransactions() {
        return mediumRiskTransactions;
    }

    public long getLowRiskTransactions() {
        return lowRiskTransactions;
    }

    public long getSuccessfulTransactions() {
        return successfulTransactions;
    }

    public long getFailedTransactions() {
        return failedTransactions;
    }
}
