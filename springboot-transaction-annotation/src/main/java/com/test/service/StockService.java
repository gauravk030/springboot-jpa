package com.test.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.test.model.Product;
import com.test.model.Stock;
import com.test.repository.StockRepository;

@Service
public class StockService {

    private final StockRepository stockRepository;

    public StockService(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    // MUST be called inside an existing transaction
    @Transactional(propagation = Propagation.MANDATORY)
    public void updateStock(Product product, int qty) {
        Stock stock = new Stock();
        stock.setProduct(product);
        stock.setQuantity(qty);
        stockRepository.save(stock);
        System.out.println("Stock updated for " + product);
    }
}
