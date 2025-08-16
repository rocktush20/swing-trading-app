package com.Algo.TradingApp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.Algo.TradingApp.models.Stock;

@Repository
public interface StockRepository extends MongoRepository<Stock, String> {

}
