package com.example.designpatterns.creational.factory;

public class NotificationFactory {
    public static Notification create(String type) {
        if (type == null) throw new IllegalArgumentException("type required");
        String t = type.trim().toLowerCase();
        if ("email".equals(t)) {
            return new EmailNotification();
        } else if ("sms".equals(t)) {
            return new SMSNotification();
        } else {
            throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}
