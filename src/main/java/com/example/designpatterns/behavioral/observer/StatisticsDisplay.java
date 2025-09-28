package com.example.designpatterns.behavioral.observer;

public class StatisticsDisplay implements Display {
    private double minTemp = Double.MAX_VALUE;
    private double maxTemp = Double.MIN_VALUE;
    private double sumTemp = 0;
    private int count = 0;

    @Override
    public void update(WeatherData data) {
        double t = data.getTemperature();
        sumTemp += t;
        count++;
        minTemp = Math.min(minTemp, t);
        maxTemp = Math.max(maxTemp, t);
        System.out.printf("[Stats] Avg=%.2f Min=%.2f Max=%.2f%n", (sumTemp / count), minTemp, maxTemp);
    }
}
