package org.example.feignclient.handlers;

import feign.RetryableException;
import feign.Retryer;

public class CustomRetryer implements Retryer {
    private final long period = 1000; // 1 second
    private int maxAttempts = 3; // Maximum number of attempts


    @Override
    public void continueOrPropagate(RetryableException e) {
        if (maxAttempts <= 0) {
            throw e;
        }
        maxAttempts--;
        try {
            Thread.sleep(period);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Retry interrupted", interruptedException);
        }
    }

    @Override
    public Retryer clone() {
        return null;
    }
}
