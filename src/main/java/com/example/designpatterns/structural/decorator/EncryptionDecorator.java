package com.example.designpatterns.structural.decorator;

import java.util.Base64;
import java.util.logging.Logger;

public class EncryptionDecorator extends MessageDecorator {
    private static final Logger logger = Logger.getLogger(EncryptionDecorator.class.getName());

    public EncryptionDecorator(MessageService inner) { super(inner); }

    @Override
    public void sendMessage(String recipient, String message) throws Exception {
        if (message == null) message = "";
        String enc = Base64.getEncoder().encodeToString(message.getBytes());
        logger.fine("Encrypted message to " + recipient);
        inner.sendMessage(recipient, enc);
    }
}
