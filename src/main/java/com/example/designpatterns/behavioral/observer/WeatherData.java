package com.example.designpatterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WeatherData {
    private double temperature;
    private double humidity;
    private final List<Display> observers = new ArrayList<>();

    public void register(Display d) {
        if (d == null) throw new IllegalArgumentException("Display must not be null");
        observers.add(d);
    }

    public void unregister(Display d) {
        observers.remove(d);
    }

    public void notifyObservers() {
        for (Display d : new ArrayList<>(observers)) {
            try {
                d.update(this);
            } catch (Exception ex) {
                System.err.println("Observer failed: " + ex.getMessage());
            }
        }
    }

    public void setMeasurements(double temperature, double humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
        notifyObservers();
    }

    public double getTemperature() { return temperature; }
    public double getHumidity() { return humidity; }
}
