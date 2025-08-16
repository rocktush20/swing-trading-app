package com.Algo.TradingApp.auth;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.zerodhatech.kiteconnect.KiteConnect;
import com.zerodhatech.kiteconnect.kitehttp.exceptions.KiteException;
import com.zerodhatech.models.User;

@Component
public class KiteAuth {

    private final KiteConnect kiteSdk;
    private final String secretKey;

    public KiteAuth(KiteConnect kiteSdk, @Value("${kite.api.secret}") String secretKey) {
        this.kiteSdk = kiteSdk;
        this.secretKey = secretKey;
    }

    public String getLoginUri() {
        return kiteSdk.getLoginURL();
    }

    public boolean logIn(String requestToken) {
        try {
            User user = kiteSdk.generateSession(requestToken, secretKey);
            kiteSdk.setAccessToken(user.accessToken);
            kiteSdk.setPublicToken(user.publicToken);
            return true;
        } catch (Exception | KiteException e) {
            e.printStackTrace();
            return false;
        }
    }
}
