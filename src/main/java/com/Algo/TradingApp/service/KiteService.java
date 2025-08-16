package com.Algo.TradingApp.service;

import java.io.IOException;

import org.json.JSONException;
import org.springframework.stereotype.Component;

import com.zerodhatech.kiteconnect.KiteConnect;
import com.zerodhatech.kiteconnect.kitehttp.exceptions.KiteException;

@Component
public class KiteService {

    private final KiteConnect kiteSdk;

    KiteService(KiteConnect kiteConnect) {
        this.kiteSdk = kiteConnect;
    }

    public double getAccountBalance() throws JSONException, IOException, KiteException {
        String balance = kiteSdk.getMargins("equity").available.liveBalance;
        return Double.valueOf(balance);
    }

}
