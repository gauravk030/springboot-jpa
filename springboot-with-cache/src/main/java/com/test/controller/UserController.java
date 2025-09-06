package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.test.model.User;
import com.test.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;
	
	@GetMapping("/getAll")
	public ResponseEntity<List<User>> getUsers() {
		List<User> users = userService.getAll();
		if(users == null ) {
			return new ResponseEntity<List<User>>(users,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<User>>(users,HttpStatus.FOUND);
	}
	
	@PostMapping("/saveUser")
	public ResponseEntity<User> saveUser(@RequestBody User user) {
		if(user == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		User newUser = userService.saveUser(user);
		return new ResponseEntity<User>(newUser,HttpStatus.CREATED);
	}
	
	@PutMapping("/updateUser")
	public ResponseEntity<User> updateUser(Integer id,@RequestBody User user) {
		if(user == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		User newUser = userService.updateUser(id,user);
		return new ResponseEntity<User>(newUser,HttpStatus.CREATED);
	}
	
	@DeleteMapping("/deleteUser")
	public ResponseEntity<Void> deleteUser(Integer id) {
		userService.deleteUser(id);
		return new ResponseEntity<Void>(HttpStatus.CREATED);
	}
	
}
