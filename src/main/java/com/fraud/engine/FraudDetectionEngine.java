package com.fraud.engine;

import com.fraud.model.Transaction;
import java.util.Arrays;
import java.util.List;

public class FraudDetectionEngine {
    public static double highAmountThreshold = 50000.0;
    public static int reviewThreshold = 40;
    public static int fraudThreshold = 75;

    private static final List<String> SAFE_LOCATIONS = Arrays.asList(
        "delhi", "new delhi", "greater noida", "noida", "mumbai", "bangalore", "patna", "kolkata"
    );

    public static void evaluate(Transaction txn, int recentTxnCount) {
        int score = 0;
        StringBuilder reasons = new StringBuilder();

        if (txn.getAmount() >= highAmountThreshold * 2) {
            score += 55;
            reasons.append("Extremely high amount (> ₹").append((int)(highAmountThreshold * 2)).append("); ");
        } else if (txn.getAmount() >= highAmountThreshold) {
            score += 35;
            reasons.append("High transaction amount; ");
        }

        String loc = txn.getLocation() == null ? "" : txn.getLocation().trim().toLowerCase();
        if (!SAFE_LOCATIONS.contains(loc)) {
            score += 35;
            reasons.append("Unusual/Foreign location (").append(txn.getLocation()).append("); ");
        }

        if (recentTxnCount >= 3) {
            score += 30;
            reasons.append("High velocity (" + (recentTxnCount + 1) + " rapid txns); ");
        }

        if (score > 100) score = 100;
        txn.setRiskScore(score);

        if (score >= fraudThreshold) {
            txn.setStatus("FRAUDULENT");
            txn.setAlertMessage("BLOCKED: " + reasons.toString());
        } else if (score >= reviewThreshold) {
            txn.setStatus("MANUAL_REVIEW");
            txn.setAlertMessage("FLAGGED: " + reasons.toString());
        } else {
            txn.setStatus("SAFE");
            txn.setAlertMessage("Verified normal transaction.");
        }
    }
}