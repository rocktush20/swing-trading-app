package com.Algo.TradingApp.schedular;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.Algo.TradingApp.schedular.algorithms.StocksAlgorithm;
import com.Algo.TradingApp.service.HolidayService;


@Component
public class AlgoSchedular {

    @Autowired
    private StocksAlgorithm algorithm;

    @Autowired
    private HolidayService holidayService;

    @Scheduled(cron = "0 0/1 21-22 * * MON-FRI")
    public void algoRunner() {
        if(holidayService.isMarketHoliday()) return;
        algorithm.run();
        LocalTime time = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println(time.format(formatter));
    }
}
