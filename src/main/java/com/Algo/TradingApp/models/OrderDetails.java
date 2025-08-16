package com.Algo.TradingApp.models;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@RequiredArgsConstructor
@Document(collection = "order-details")
public class OrderDetails {

    @Setter(AccessLevel.NONE)
    @Id
    private String id;

    private String orderType;

    private double price;

    private final int quantity;

    private double profit;
    
    private final Date date;
}
