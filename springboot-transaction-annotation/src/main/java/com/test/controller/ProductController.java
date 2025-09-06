package com.test.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.test.model.User;
import com.test.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	@Autowired
	private ProductService productService;

	@GetMapping("/checkStock1")
	public ResponseEntity<User> checkStockRepeatableRead(@RequestBody(required = true) Long productId) {
		if(productId == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		productService.checkStockRepeatableRead(productId);
		return new ResponseEntity<User>(HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/checkStock2")
	public ResponseEntity<User> checkStockSerializable(@RequestBody(required = true) Long productId) {
		if(productId == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		productService.checkStockSerializable(productId);
		return new ResponseEntity<User>(HttpStatus.ACCEPTED);
	}
}
