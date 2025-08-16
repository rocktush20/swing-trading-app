package com.Algo.TradingApp.service;

import java.io.IOException;
import java.util.List;

import org.json.JSONException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.Algo.TradingApp.models.Stock;
import com.Algo.TradingApp.models.enums.DeliveryOrder;
import com.Algo.TradingApp.repository.StockRepository;
import com.zerodhatech.kiteconnect.KiteConnect;
import com.zerodhatech.kiteconnect.kitehttp.exceptions.KiteException;
import com.zerodhatech.models.OrderParams;

import jakarta.annotation.PostConstruct;

@Service
public class StockService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private KiteConnect kiteSdk;

    private List<Stock> stocks;

    private String variety = "regular";

    private final String stockUri = "https://www.google.com/finance/quote/%s:%s";
    private final String stockExchange = "NSE";
    private final String stockExchangeIndex = "INDEXNSE";
    private final String classOfPrice = "YMlKec fxKbKc";

    @PostConstruct
    public void refreshStockList() {
        stocks = stockRepository.findAll();
    }

    public List<Stock> getAllStocks() {
        return this.stocks;
    }

    public double getLtp(Stock stock) throws RestClientException, IOException{
        String uri = String.format(stockUri, stock.getTradingSymbol(), stock.isIndex() ? stockExchangeIndex : stockExchange);
        String response = callGoogleFinance(uri);
        String price = fetchPriceFromHtml(response);
        String trimPrice = price.replaceAll("[₹,]", "");
        return Double.valueOf(trimPrice);
    }

    public void placeOrder(Stock stock, String transactionType, String orderType, Double price, int quantity) 
    throws JSONException, IOException, KiteException {
        OrderParams orderParams = new OrderParams();
        orderParams.tradingsymbol = stock.getTradingSymbol();
        orderParams.exchange = DeliveryOrder.EXCHANGE.get();
        orderParams.validity = DeliveryOrder.VALIDITY.get();
        orderParams.product = DeliveryOrder.PRODUCT.get();
        orderParams.orderType = orderType;
        orderParams.transactionType = transactionType;
        orderParams.quantity = quantity;
        orderParams.price = price;

        kiteSdk.placeOrder(orderParams, variety);
    }

    private String callGoogleFinance(String uri) throws RestClientException {
        ResponseEntity<?> response = restTemplate.getForEntity(uri, String.class);
        return response.getBody().toString();
    }
    
    private String fetchPriceFromHtml(String html) throws IOException{
        Document parsed = Jsoup.parse(html);
        Elements price = parsed.getElementsByClass(classOfPrice);
        if(price == null || price.size() == 0) {
            throw new IOException("not able to parse file from html");
        }
        return price.text();
    }
}