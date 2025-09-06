package com.test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.test.model.Order;
import com.test.model.User;
import com.test.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;

	@PostMapping("/process")
	public ResponseEntity<User> paymentProcess(@RequestBody(required = true) Order order) {
		if(order == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		paymentService.processPayment(order);
		return new ResponseEntity<User>(HttpStatus.ACCEPTED);
	}

}
