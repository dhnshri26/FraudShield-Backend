
package com.fraudshield.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.fraudshield.alert.FraudAlertService;
import com.fraudshield.entity.FraudAlert;

@RestController
@RequestMapping("/api/fraud-alerts")
@CrossOrigin(origins = "*")
public class FraudAlertController {

    private final FraudAlertService fraudAlertService;

    public FraudAlertController(FraudAlertService fraudAlertService) {
        this.fraudAlertService = fraudAlertService;
    }

    // Get all fraud alerts
    @GetMapping
    public ResponseEntity<List<FraudAlert>> getAllAlerts() {
        return ResponseEntity.ok(fraudAlertService.getAllAlerts());
    }

    // Get alert by ID
    @GetMapping("/{id}")
    public ResponseEntity<FraudAlert> getAlertById(@PathVariable Long id) {
        return fraudAlertService.getAlertById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get alerts by risk level
    @GetMapping("/risk/{riskLevel}")
    public ResponseEntity<List<FraudAlert>> getAlertsByRiskLevel(
            @PathVariable String riskLevel) {
        return ResponseEntity.ok(
                fraudAlertService.getAlertsByRiskLevel(riskLevel));
    }

    // Get alerts by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<FraudAlert>> getAlertsByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(
                fraudAlertService.getAlertsByStatus(status));
    }

    // Update alert status
    @PutMapping("/{id}/status")
    public ResponseEntity<FraudAlert> updateAlertStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                fraudAlertService.updateAlertStatus(id, status));
    }
}
