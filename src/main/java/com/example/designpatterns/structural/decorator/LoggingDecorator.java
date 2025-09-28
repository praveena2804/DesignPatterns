package com.example.designpatterns.structural.decorator;

import java.util.logging.Logger;

public class LoggingDecorator extends MessageDecorator {
    private static final Logger logger = Logger.getLogger(LoggingDecorator.class.getName());

    public LoggingDecorator(MessageService inner) { super(inner); }

    @Override
    public void sendMessage(String recipient, String message) throws Exception {
        logger.info("About to send message to " + recipient + " (length=" + (message == null ? 0 : message.length()) + ")");
        inner.sendMessage(recipient, message);
        logger.info("Message send completed to " + recipient);
    }
}
