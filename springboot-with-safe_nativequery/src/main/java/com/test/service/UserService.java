package com.test.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.test.model.User;
import com.test.repository.UserRepository;
import com.test.repository.UserRepositoryCustom;

@Service
public class UserService{
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private UserRepositoryCustom userRepoCustom;
		
	public List<User> getAll(){
		return userRepo.findAll();
	}
	
	public User saveUser(User user){
		return userRepo.save(user);
	}
	
	public User findByNameNative(String name){
		return userRepo.findByNameNative(name);
	}
	
	public List<User> findUsersByNameCriteria(String name){
		return userRepoCustom.findUsersByNameCriteria(name);
	}
}