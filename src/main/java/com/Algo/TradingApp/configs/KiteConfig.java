package com.Algo.TradingApp.configs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import com.zerodhatech.kiteconnect.KiteConnect;

@Configuration
public class KiteConfig {

    private final String apiKey;
    private final String userId;

    public KiteConfig(
        @Value("${kite.api.key}") String apiKey,
        @Value("${kite.userid}") String userId) {
            this.apiKey = apiKey;
            this.userId = userId;
        }

    @Bean
    KiteConnect kiteConnect() {
        KiteConnect kiteSdk = new KiteConnect(apiKey);
        kiteSdk.setUserId(userId);
        return kiteSdk;
    }

    @Bean
    RestTemplate restTemplate() {
        return new RestTemplate();
    }
}