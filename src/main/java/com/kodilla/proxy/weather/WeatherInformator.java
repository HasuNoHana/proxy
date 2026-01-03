package com.kodilla.proxy.weather;

public interface WeatherInformator {
    public String getWeather() throws InterruptedException;

    public void refreshData() throws InterruptedException;
}
