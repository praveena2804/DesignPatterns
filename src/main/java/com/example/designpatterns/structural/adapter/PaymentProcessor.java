package com.example.designpatterns.structural.adapter;

public interface PaymentProcessor {
    boolean processPayment(String transactionId, double amount) throws Exception;
}
