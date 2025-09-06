package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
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

	@PutMapping("/udpateByUserName")
	public ResponseEntity<String> udpateByUserName(@RequestParam(name="id") Integer id,@RequestParam(name="name") String name) {
		if(id == null ) {
			return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
		}
		int updated =  userService.updateUser(id,name);
		return new ResponseEntity<String>("updated succesfully",HttpStatus.FOUND);
	}
	
	@DeleteMapping("/deleteByUserName")
	public ResponseEntity<String> deleteByUserName(@RequestParam(name="name") String name) {
		if(name == null ) {
			return new ResponseEntity<String>(HttpStatus.BAD_REQUEST);
		}
		int deleted =  userService.deleteUser(name);
		return new ResponseEntity<String>("deleted succesfully",HttpStatus.FOUND);
	}
}
