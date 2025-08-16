package com.Algo.TradingApp.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@RequiredArgsConstructor
@Document(collection = "stock")
public class Stock {

    @Id
    @Indexed
    private final String tradingSymbol;

    private final String name;

    private double lastHighPrice;

    private final boolean isIndex;

    private int volatility;

    private int percentage;

    private int lastBuyPrice;

}
