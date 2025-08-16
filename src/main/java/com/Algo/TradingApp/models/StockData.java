package com.Algo.TradingApp.models;

import java.sql.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@CompoundIndex(name = "date_idx", def = "{'stock' : 1, 'date' : 1}")
@Getter
@RequiredArgsConstructor
@Document(collection = "stock-data")
public class StockData {

    @Id
    private String id;

    @DBRef
    private final Stock stock;

    private final double dayHigh;

    private final double dayLow;

    private final double dayAvg;

    private final Date date;
}
