package com.example.designpatterns.behavioral.strategy;

public class UpperCaseStrategy implements TextFormatStrategy {
    @Override
    public String format(String input) {
        if (input == null) return "";
        return input.toUpperCase();
    }
}
