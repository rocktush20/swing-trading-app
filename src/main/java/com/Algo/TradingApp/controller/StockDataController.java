package com.Algo.TradingApp.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;

import com.Algo.TradingApp.models.Stock;
import com.Algo.TradingApp.repository.StockRepository;
import com.Algo.TradingApp.service.HolidayService;
import com.Algo.TradingApp.service.StockService;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/stock")
public class StockDataController {

    @Autowired
    private StockRepository repository;

    @Autowired
    private StockService stockService;

    @Autowired
    private HolidayService holidayService;

    @PostMapping("/add-stocks")
    public ResponseEntity<String> addStocks(@RequestBody List<Stock> stocks) {
        try {
            repository.saveAll(stocks);
            return new ResponseEntity<>("Success", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Please send correct data", HttpStatus.BAD_REQUEST);
        }
    } 

    @GetMapping("/price")
    public ResponseEntity<?> getPrice(@RequestBody Stock stock) {
        try {
            double price = stockService.getLtp(stock);
            return new ResponseEntity<>(price, HttpStatus.OK);
        } catch (RestClientException e) {
            e.printStackTrace();
            return new ResponseEntity<>("connection issue in api", HttpStatus.BAD_GATEWAY);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>("not able to parse price pls check trading symbol that provided", HttpStatus.BAD_REQUEST);
        } 
    }
    
    @GetMapping("/all_stocks")
    public List<Stock> getAllStcoks() {
        return stockService.getAllStocks();
    }
    
    @GetMapping("/getHolidays")
    public List<String> getHolidaysList() {
        return holidayService.getHolidays();
    }
    
}
