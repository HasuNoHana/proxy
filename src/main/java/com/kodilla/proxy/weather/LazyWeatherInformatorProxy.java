package com.kodilla.proxy.weather;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LazyWeatherInformatorProxy extends PostgresWeatherInformator implements WeatherInformator{

    private static WeatherInformator weatherInformator = null;

    private LazyWeatherInformatorProxy () throws InterruptedException {

    }
    public static WeatherInformator getLazyProxy() throws InterruptedException {
        if(weatherInformator == null){
            weatherInformator = new PostgresWeatherInformator();
        }
        return weatherInformator;
    }


//    @Override
//    public String getWeather() throws InterruptedException {
//        if (weatherInformator == null) {
//            log.info("Create service in proxy");
//            weatherInformator = new PostgresWeatherInformator();
//        }
//        log.info("Get weather in proxy");
//        return weatherInformator.getWeather();
//    }
//
//    @Override
//    public void refreshData() throws InterruptedException {
//        if (weatherInformator == null) {
//            log.info("Create service in proxy");
//            weatherInformator = new PostgresWeatherInformator();
//        } else {
//        log.info("Refresh data in proxy");
//            weatherInformator.refreshData();
//
//        }
//    }
}
