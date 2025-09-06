package com.test.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import com.test.model.Product;
import com.test.repository.ProductRepository;

/**
 * In REPEATABLE_READ, another transaction inserting a new row will be visible → phantom row.
 * In SERIALIZABLE, the insert will wait until this transaction finishes → no phantom row.
 * 
 * Summary:
 * REPEATABLE_READ → stable reads for rows, but phantoms possible.
 * SERIALIZABLE → everything is consistent, but expensive.
 */
@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    // REPEATABLE_READ example
    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public void checkStockRepeatableRead(Long productId) {
        System.out.println("Transaction started: REPEATABLE_READ");
        
        Product p1 = repo.findById(productId).orElseThrow();
        System.out.println("First read: " + p1.getQuantity());

        // Simulate some delay so another transaction can update
        try { Thread.sleep(5000); } catch (InterruptedException e) {}

        Product p2 = repo.findById(productId).orElseThrow();
        System.out.println("Second read: " + p2.getQuantity());
    }

    // SERIALIZABLE example
    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void checkStockSerializable(Long productId) {
        System.out.println("Transaction started: SERIALIZABLE");
        
        Product p1 = repo.findById(productId).orElseThrow();
        System.out.println("First read: " + p1.getQuantity());

        try { Thread.sleep(5000); } catch (InterruptedException e) {}

        Product p2 = repo.findById(productId).orElseThrow();
        System.out.println("Second read: " + p2.getQuantity());
    }
    
    
    @Transactional(isolation = Isolation.REPEATABLE_READ)
    public void findProductsRepeatableRead() {
        System.out.println("Tx started: REPEATABLE_READ");

        List<Product> list1 = repo.findAll();  // returns 5 rows
        System.out.println("First query count: " + list1.size());

        try { Thread.sleep(5000); } catch (InterruptedException e) {}

        List<Product> list2 = repo.findAll();  // may return 6 rows if another tx inserts new
        System.out.println("Second query count: " + list2.size());
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    public void findProductsSerializable() {
        System.out.println("Tx started: SERIALIZABLE");

        List<Product> list1 = repo.findAll();  // returns 5 rows
        System.out.println("First query count: " + list1.size());

        try { Thread.sleep(5000); } catch (InterruptedException e) {}

        List<Product> list2 = repo.findAll();  // still returns 5 rows (phantom prevented)
        System.out.println("Second query count: " + list2.size());
    }
}
