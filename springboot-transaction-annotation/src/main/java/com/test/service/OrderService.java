package com.test.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.test.model.Order;
import com.test.model.Product;
import com.test.repository.OrderRepository;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final PaymentService paymentService;
    private final StockService stockService;

    public OrderService(OrderRepository orderRepository, PaymentService paymentService,StockService stockService) {
        this.orderRepository = orderRepository;
        this.paymentService = paymentService;
        this.stockService = stockService;
    }

    @Transactional
    public void confirmOrder(Order order) {
        try {
            paymentService.processPayment(order); // NESTED transaction
        } catch (Exception e) {
            System.out.println("Payment rolled back, but continue order...");
        }

        order.setStockUpdated(true);
        orderRepository.save(order);
    }
    
    @Transactional
    public void placeOrder(Product product) {
        System.out.println("Placing order...");
        stockService.updateStock(product, 10); // Works fine (inside TX)
    }

    public void placeOrderWithoutTx(Product product) {
        System.out.println("Placing order without transaction...");
        stockService.updateStock(product, 10); // throws exception
    }
}
