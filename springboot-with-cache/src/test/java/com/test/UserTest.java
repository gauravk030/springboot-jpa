package com.test;

import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.test.model.User;
import com.test.service.UserService;

@SpringBootTest
public class UserTest {
	@Autowired
	private UserService userService;

	@Test
	public void testCache() {
	    List<User> users =  userService.getAll(); // First call -> prints "Fetching from DB..."
	    Assertions.assertEquals(1, users.size());
	    users = userService.getAll(); // Second call -> should NOT print anything
	    Assertions.assertEquals(1, users.size());
	}
}
