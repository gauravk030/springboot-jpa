package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.model.onetoone.unidirection.User;
import com.test.service.OneToOneMappingService;

@RestController
@RequestMapping("/oneToOne")
public class OneToOneMappingController {

	@Autowired
	private OneToOneMappingService userService;
	
	@GetMapping("/unidirection/getAll")
	public ResponseEntity<List<User>> getUsers() {
		List<User> users = userService.getUniDirAll();
		if(users == null ) {
			return new ResponseEntity<List<User>>(users,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<User>>(users,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/unidirection/saveUser")
	public ResponseEntity<User> saveUniDirUser(@RequestBody User user) {
		if(user == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		User newUser = userService.saveUniDirUser(user);
		return new ResponseEntity<User>(newUser,HttpStatus.CREATED);
	}
	
	@GetMapping("/bidirection/getAll")
	public ResponseEntity<List<com.test.model.onetoone.bidirection.User>> getBiDirAll() {
		List<com.test.model.onetoone.bidirection.User> users = userService.getBiDirAll();
		if(users == null ) {
			return new ResponseEntity<List<com.test.model.onetoone.bidirection.User>>(users,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<com.test.model.onetoone.bidirection.User>>(users,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/bidirection/saveUser")
	public ResponseEntity<com.test.model.onetoone.bidirection.User> saveBiDirUser(@RequestBody com.test.model.onetoone.bidirection.User user) {
		if(user == null) {
			return new ResponseEntity<com.test.model.onetoone.bidirection.User>(HttpStatus.BAD_REQUEST);
		}
		com.test.model.onetoone.bidirection.User newUser = userService.saveBiDirUser(user);
		return new ResponseEntity<com.test.model.onetoone.bidirection.User>(newUser,HttpStatus.CREATED);
	}
	
}
