
package com.fraudshield.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fraudshield.entity.FraudAlert;

public interface FraudAlertRepository extends JpaRepository<FraudAlert, Long> {

    List<FraudAlert> findByRiskLevel(String riskLevel);

    List<FraudAlert> findByAlertStatus(String alertStatus);
    
    long countByAlertStatus(String alertStatus);
}
