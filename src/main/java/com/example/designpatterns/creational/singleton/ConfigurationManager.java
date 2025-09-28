package com.example.designpatterns.creational.singleton;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConfigurationManager {
    private static volatile ConfigurationManager INSTANCE;
    private final Map<String, String> props = new ConcurrentHashMap<>();

    private ConfigurationManager() {
        // load defaults; in real system load from file/secure store
        props.put("app.name", "DesignPatternsDemo");
        props.put("retry.maxAttempts", "3");
        props.put("retry.initialDelayMs", "200");
    }

    public static ConfigurationManager getInstance() {
        if (INSTANCE == null) {
            synchronized (ConfigurationManager.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ConfigurationManager();
                }
            }
        }
        return INSTANCE;
    }

    public String get(String key, String defaultValue) {
        if (key == null) return defaultValue;
        return props.getOrDefault(key, defaultValue);
    }

    public void set(String key, String value) {
        if (key == null) throw new IllegalArgumentException("key must not be null");
        if (value == null) throw new IllegalArgumentException("value must not be null");
        props.put(key, value);
    }
}
