package com.test.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.test.model.User;
import com.test.repository.UserRepository;

@Service
public class UserService{
	
	@Autowired(required = true)
	private UserRepository userRepo;
		
	public List<User> getAll(){
		return userRepo.getAllUsers();
	}
		
	public int updateUser(Integer id,String name) {
		return userRepo.updateUser(id, name);
	}
	
	public int deleteUser(String name) {
		return userRepo.deleteUser(name);
	}
}