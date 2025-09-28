package com.example.designpatterns.structural.adapter;

import com.example.designpatterns.util.TransientException;
import com.example.designpatterns.util.RetryHandler;

import java.util.concurrent.Callable;
import java.util.logging.Logger;

public class LegacyPaymentAdapter implements PaymentProcessor {
    private static final Logger logger = Logger.getLogger(LegacyPaymentAdapter.class.getName());
    private final LegacyPaymentGateway legacy;

    public LegacyPaymentAdapter(LegacyPaymentGateway legacy) {
        this.legacy = legacy;
    }

    @Override
    public boolean processPayment(String transactionId, double amount) throws Exception {
        if (transactionId == null || transactionId.isBlank()) throw new IllegalArgumentException("transactionId required");
        if (amount <= 0) throw new IllegalArgumentException("amount must be positive");

        String xml = String.format("<payment><tx>%s</tx><amount>%.2f</amount></payment>", transactionId, amount);

        Callable<Boolean> task = () -> {
            try {
                String resp = legacy.makePaymentXml(xml);
                logger.info("Legacy response: " + (resp == null ? "null" : resp));
                return resp != null && resp.contains("<status>OK</status>");
            } catch (Exception e) {
                // wrap as transient to let RetryHandler decide
                throw new TransientException("Legacy gateway failed: " + e.getMessage(), e);
            }
        };

        // Use retry handler configured by ConfigurationManager defaults
        int maxAttempts = Integer.parseInt(com.example.designpatterns.creational.singleton.ConfigurationManager.getInstance().get("retry.maxAttempts", "3"));
        long initial = Long.parseLong(com.example.designpatterns.creational.singleton.ConfigurationManager.getInstance().get("retry.initialDelayMs", "200"));

        return RetryHandler.executeWithRetry(task, maxAttempts, initial);
    }
}
