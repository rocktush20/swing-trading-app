package com.Algo.TradingApp.schedular.algorithms;

import java.io.IOException;
import java.util.List;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;

import com.Algo.TradingApp.models.Stock;
import com.Algo.TradingApp.models.enums.TransactionType;
import com.Algo.TradingApp.service.StockService;
import com.zerodhatech.kiteconnect.kitehttp.exceptions.KiteException;

@Component
public class StocksAlgorithm {

    private final StockService service;

    public StocksAlgorithm(StockService service) {
        this.service = service;
    }

    public void run() {
        List<Stock> stocks = service.getAllStocks();

        stocks.stream().forEach(stock -> {
            try{
                double ltp = service.getLtp(stock);
                double lhp = stock.getLastHighPrice();
                
                if(ltp < lhp) {
                    double percentageDip = ((ltp-lhp)/lhp) * 100;
                    if(percentageDip > stock.getVolatility()) {
                        try {
                            service.placeOrder(stock, TransactionType.BUY.name(), "LIMIT", ltp, 10);
                        } catch (Exception | KiteException e) {
                            e.printStackTrace();
                            System.out.println(e.getMessage());
                        }
                    }
                }

            } catch(RestClientException e) {
                e.printStackTrace();
                System.out.println("real time ltp fetch api issue");
            } catch(IOException e) {
                e.printStackTrace();
                System.out.println("not able to fetch ltp from response html");
            }
        });
    }

}
