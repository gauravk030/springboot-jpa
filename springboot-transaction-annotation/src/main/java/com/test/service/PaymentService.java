package com.test.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import com.test.model.Order;
import com.test.repository.OrderRepository;

@Service
public class PaymentService {

    private final OrderRepository orderRepository;
	@Autowired
	private ReportService repService;

    public PaymentService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(propagation = Propagation.NESTED)
    public void processPayment(Order order) {
        // Here is payment process logic
    	order.setPaymentSuccess(true);
        orderRepository.save(order);

        // Simulate payment failure
        if (true) {
            throw new RuntimeException("Payment failed!");
        }
    }
    
    @Transactional
    public void processBusiness() {
        // inside a transaction
        System.out.println("Processing business logic...");

        // this will throw IllegalTransactionStateException
        repService.generateReport("Monthly Report");
    }

    public void processWithoutTx() {
        // outside a transaction
    	repService.generateReport("Adhoc Report"); // works fine
    }
}