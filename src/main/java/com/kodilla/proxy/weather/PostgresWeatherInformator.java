package com.kodilla.proxy.weather;


import lombok.extern.slf4j.Slf4j;

@Slf4j
public class PostgresWeatherInformator implements WeatherInformator {

    public PostgresWeatherInformator() throws InterruptedException {
        log.info("Service constructor");
        this.refreshData();
    }

    @Override
    public String getWeather() {
        log.info("Get weather in service");
        return "Jest ladna pogoda! :D";
    }

    @Override
    public void refreshData() throws InterruptedException {
        log.info("Refresh data in service");
        Thread.sleep(5000);
    }
}
