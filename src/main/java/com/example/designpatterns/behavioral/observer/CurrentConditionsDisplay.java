package com.example.designpatterns.behavioral.observer;

public class CurrentConditionsDisplay implements Display {
    private String name;

    public CurrentConditionsDisplay(String name) { this.name = name; }

    @Override
    public void update(WeatherData data) {
        System.out.printf("[%s] Current conditions: Temp = %.2f C, Humidity = %.2f%%%n",
                name, data.getTemperature(), data.getHumidity());
    }
}
