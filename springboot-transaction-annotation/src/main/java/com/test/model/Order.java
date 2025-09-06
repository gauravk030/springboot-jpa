package com.test.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @OneToOne(cascade = CascadeType.ALL)
    private Product product;
    private boolean paymentSuccess;
    private boolean stockUpdated;
    
	public Order(Long id, Product product, boolean paymentSuccess, boolean stockUpdated) {
		super();
		this.id = id;
		this.product = product;
		this.paymentSuccess = paymentSuccess;
		this.stockUpdated = stockUpdated;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public boolean isPaymentSuccess() {
		return paymentSuccess;
	}
	public void setPaymentSuccess(boolean paymentSuccess) {
		this.paymentSuccess = paymentSuccess;
	}
	public boolean isStockUpdated() {
		return stockUpdated;
	}
	public void setStockUpdated(boolean stockUpdated) {
		this.stockUpdated = stockUpdated;
	}
}