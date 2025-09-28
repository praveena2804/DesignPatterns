package com.example.designpatterns.util;

import java.util.concurrent.Callable;
import java.util.logging.Logger;

public class RetryHandler {
    private static final Logger logger = Logger.getLogger(RetryHandler.class.getName());

    public static <T> T executeWithRetry(Callable<T> task, int maxAttempts, long initialDelayMs) throws Exception {
        if (task == null) throw new IllegalArgumentException("task must not be null");
        if (maxAttempts < 1) throw new IllegalArgumentException("maxAttempts must be >= 1");
        long delay = Math.max(10, initialDelayMs);
        int attempt = 0;
        while (true) {
            attempt++;
            try {
                return task.call();
            } catch (TransientException te) {
                logger.warning("Transient error on attempt " + attempt + ": " + te.getMessage());
                if (attempt >= maxAttempts) {
                    logger.severe("Max attempts reached. Giving up.");
                    throw te;
                }
                // exponential backoff with jitter
                long jitter = (long)(Math.random() * 200);
                long sleep = delay + jitter;
                logger.info("Retrying after " + sleep + "ms");
                try { Thread.sleep(sleep); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); throw ie; }
                delay *= 2;
            }
        }
    }
}
