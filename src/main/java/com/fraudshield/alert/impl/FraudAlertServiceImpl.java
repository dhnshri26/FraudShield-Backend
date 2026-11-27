
package com.fraudshield.alert.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.fraudshield.alert.FraudAlertService;
import com.fraudshield.entity.FraudAlert;
import com.fraudshield.repository.FraudAlertRepository;

@Service
public class FraudAlertServiceImpl implements FraudAlertService {

    private final FraudAlertRepository fraudAlertRepository;

    public FraudAlertServiceImpl(FraudAlertRepository fraudAlertRepository) {
        this.fraudAlertRepository = fraudAlertRepository;
    }

    @Override
    public FraudAlert createAlert(FraudAlert alert) {
        return fraudAlertRepository.save(alert);
    }

    @Override
    public List<FraudAlert> getAllAlerts() {
        return fraudAlertRepository.findAll();
    }

    @Override
    public Optional<FraudAlert> getAlertById(Long id) {
        return fraudAlertRepository.findById(id);
    }

    @Override
    public List<FraudAlert> getAlertsByRiskLevel(String riskLevel) {
        return fraudAlertRepository.findByRiskLevel(riskLevel);
    }

    @Override
    public List<FraudAlert> getAlertsByStatus(String alertStatus) {
        return fraudAlertRepository.findByAlertStatus(alertStatus);
    }

    @Override
    public FraudAlert updateAlertStatus(Long id, String status) {

        FraudAlert alert = fraudAlertRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fraud alert not found"));

        alert.setAlertStatus(status);

        return fraudAlertRepository.save(alert);
    }
}
