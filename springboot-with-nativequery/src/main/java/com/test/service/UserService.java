package com.test.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.test.model.User;
import com.test.repository.UserRepository;

@Service
public class UserService{
	
	@Autowired
	private UserRepository userRepo;
		
	public List<User> getAll(){
		return userRepo.findAll();
	}
	
	public User saveUser(User user) {
		return userRepo.save(user);
	}
	
	public User findByNameNative(String name) {
		return userRepo.findByNameNative(name);
	}
	
	public  List<Object[]> findIdAndName() {
		return userRepo.findIdAndName();
	}
	public void updateUserName(Integer id, String name) {
		userRepo.updateUserName(id,name);
	}
	
}