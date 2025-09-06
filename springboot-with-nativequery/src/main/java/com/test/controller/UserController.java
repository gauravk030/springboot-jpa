package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
	
	// Read Form data to save into DB
	@PostMapping("/saveUser")
	public ResponseEntity<User> saveUser(@RequestBody User user) {
		if(user == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		User newUser = userService.saveUser(user);
		return new ResponseEntity<User>(newUser,HttpStatus.CREATED);
	}
	
	@GetMapping("/getUser/{name}")
	public ResponseEntity<User> findByNameNative(@PathVariable("name") String name) {
		if(name == null) {
			return new ResponseEntity<User>(HttpStatus.BAD_REQUEST);
		}
		User newUser = userService.findByNameNative(name);
		return new ResponseEntity<User>(newUser,HttpStatus.FOUND);
	}
	
	@GetMapping("/getByIdName")
	public ResponseEntity<List<Object[]>> findIdAndName() {
		List<Object[]> newUser = userService.findIdAndName();
		return new ResponseEntity<List<Object[]>>(newUser,HttpStatus.FOUND);
	}
	
	@PutMapping("/updateByName")
	public ResponseEntity<Void> updateUserName(@RequestParam(name="id",required = true) Integer id,@RequestParam(name="name",required = false) String name) {
		userService.updateUserName(id,name);
		return new ResponseEntity<Void>(HttpStatus.OK);
	}
}
