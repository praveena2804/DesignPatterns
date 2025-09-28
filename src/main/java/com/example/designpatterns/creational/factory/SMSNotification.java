package com.example.designpatterns.creational.factory;

import com.example.designpatterns.util.TransientException;
import java.util.logging.Logger;

public class SMSNotification implements Notification {
    private static final Logger logger = Logger.getLogger(SMSNotification.class.getName());

    @Override
    public void send(String to, String message) throws Exception {
        if (to == null || to.isBlank()) throw new IllegalArgumentException("recipient required");
        // simulate transient failure randomly
        if (Math.random() < 0.25) throw new TransientException("SMS gateway temporarily unavailable");
        logger.info("Sending SMS to " + to + ": " + message);
        // In real system integrate with SMS provider
    }
}
