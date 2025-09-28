package com.example.designpatterns.behavioral.strategy;

import java.util.Objects;

public class TextFormatter {
    private TextFormatStrategy strategy;

    public TextFormatter(TextFormatStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy must not be null");
    }

    public void setStrategy(TextFormatStrategy strategy) {
        this.strategy = Objects.requireNonNull(strategy, "strategy must not be null");
    }

    public String format(String input) {
        return strategy.format(input);
    }
}
