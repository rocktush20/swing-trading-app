package com.Algo.TradingApp.models;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;


@Setter
@Getter
@RequiredArgsConstructor
@Document(collection = "holdings")
public class Holdings {

    @Setter(AccessLevel.NONE)
    @Id
    private String id;

    @Indexed
    @DBRef
    private final Stock stock;

    private int totalQuantity;

    private double avgPrice;

    @DBRef
    private final List<OrderDetails> orders;
}
