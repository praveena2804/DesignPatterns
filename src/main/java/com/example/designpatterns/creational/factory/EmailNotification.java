package com.example.designpatterns.creational.factory;

import com.example.designpatterns.util.TransientException;
import java.util.logging.Logger;

public class EmailNotification implements Notification {
    private static final Logger logger = Logger.getLogger(EmailNotification.class.getName());

    @Override
    public void send(String to, String message) throws Exception {
        if (to == null || to.isBlank()) throw new IllegalArgumentException("recipient required");
        // simulate transient failure randomly
        if (Math.random() < 0.3) throw new TransientException("SMTP connection timed out");
        logger.info("Sending EMAIL to " + to + ": " + message);
        // In real system integrate with SMTP client
    }
}
