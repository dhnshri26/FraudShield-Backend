
package com.fraudshield.alert;

import java.util.List;
import java.util.Optional;

import com.fraudshield.entity.FraudAlert;

public interface FraudAlertService {

    FraudAlert createAlert(FraudAlert alert);

    List<FraudAlert> getAllAlerts();

    Optional<FraudAlert> getAlertById(Long id);

    List<FraudAlert> getAlertsByRiskLevel(String riskLevel);

    List<FraudAlert> getAlertsByStatus(String alertStatus);

    FraudAlert updateAlertStatus(Long id, String status);
}
