package com.example.designpatterns.structural.decorator;

import java.util.logging.Logger;

public class SimpleMessageService implements MessageService {
    private static final Logger logger = Logger.getLogger(SimpleMessageService.class.getName());

    @Override
    public void sendMessage(String recipient, String message) throws Exception {
        if (recipient == null || recipient.isBlank()) throw new IllegalArgumentException("recipient required");
        logger.info("Sending message to " + recipient + ": " + message);
    }
}
