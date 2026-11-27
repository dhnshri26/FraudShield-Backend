
package com.fraudshield.fraud;

import com.fraudshield.entity.Transaction;

public interface FraudDetectionService {

    String analyzeTransaction(Transaction transaction);

}
