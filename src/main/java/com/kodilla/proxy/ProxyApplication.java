package com.kodilla.proxy;

import com.kodilla.proxy.weather.LazyWeatherInformatorProxy;
import com.kodilla.proxy.weather.PostgresWeatherInformator;
import com.kodilla.proxy.weather.WeatherInformator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Random;

@Slf4j
@SpringBootApplication
public class ProxyApplication {

	public static void main(String[] args) throws InterruptedException {
//        long begin = System.currentTimeMillis();
//        for (int i=0; i<5; i++) {
//            DbDataRetriver dbDataRetriver = new LazyDataRetriverProxy();
//            int number = new Random().nextInt(100);
//            if(number < 10)
//                System.out.println(dbDataRetriver.getFirstValue());
//            else if (number < 20)
//                System.out.println(dbDataRetriver.getSecondValue());
//            else if (number < 30)
//                System.out.println(dbDataRetriver.getThirdValue());
//
//            System.out.println("Finished");
//        }
//        long end = System.currentTimeMillis();
//        System.out.println("Execution time " + (end-begin));

        log.info("Start");
        long begin = System.currentTimeMillis();

        for (int i=0; i<5; i++) {
            int number = new Random().nextInt(100);
            WeatherInformator weatherInformator = LazyWeatherInformatorProxy.getLazyProxy();
            if(number < 20) {
                log.info("Refresing in application");
                weatherInformator.refreshData();
            }

            log.info("Get weather in application");
            System.out.println(weatherInformator.getWeather());
        }

        log.info("End");
        long end = System.currentTimeMillis();
        System.out.println("Execution time " + (end-begin));
	}

}
