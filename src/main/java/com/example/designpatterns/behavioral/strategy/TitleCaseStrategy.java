package com.example.designpatterns.behavioral.strategy;

public class TitleCaseStrategy implements TextFormatStrategy {
    @Override
    public String format(String input) {
        if (input == null || input.isBlank()) return "";
        String[] parts = input.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            if (p.length() > 0) {
                sb.append(Character.toUpperCase(p.charAt(0)));
                if (p.length() > 1) sb.append(p.substring(1).toLowerCase());
            }
            sb.append(' ');
        }
        return sb.toString().trim();
    }
}
