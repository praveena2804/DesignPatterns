package com.example.designpatterns.creational.factory;

public interface Notification {
    void send(String to, String message) throws Exception;
}
