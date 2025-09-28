package com.example.designpatterns.structural.decorator;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.logging.Logger;
import java.util.zip.GZIPOutputStream;

public class CompressionDecorator extends MessageDecorator {
    private static final Logger logger = Logger.getLogger(CompressionDecorator.class.getName());

    public CompressionDecorator(MessageService inner) { super(inner); }

    @Override
    public void sendMessage(String recipient, String message) throws Exception {
        if (message == null) message = "";
        byte[] compressed = compress(message.getBytes());
        String b64 = Base64.getEncoder().encodeToString(compressed);
        logger.fine("Compressed message to " + recipient);
        inner.sendMessage(recipient, b64);
    }

    private byte[] compress(byte[] data) throws IOException {
        try (ByteArrayOutputStream bos = new ByteArrayOutputStream();
             GZIPOutputStream gzip = new GZIPOutputStream(bos)) {
            gzip.write(data);
        return bos.toByteArray();
        }
    }
}
