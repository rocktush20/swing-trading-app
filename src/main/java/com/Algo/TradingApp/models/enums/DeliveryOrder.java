package com.Algo.TradingApp.models.enums;

public enum DeliveryOrder {
    EXCHANGE("NSE"),
    VALIDITY("DAY"),
    PRODUCT("CNC");


    private final String value;

    DeliveryOrder(String value) {
        this.value = value;
    }
    
    public String get() {
        return this.value;
    }
}
