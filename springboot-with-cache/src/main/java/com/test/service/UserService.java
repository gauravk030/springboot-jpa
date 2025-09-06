package com.test.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.test.model.User;
import com.test.repository.UserRepository;

@Service
public class UserService{
	
	@Autowired
	private UserRepository userRepo;
	
	@Cacheable(value="User")
	public List<User> getAll(){
		System.out.println("Fetching from DB...");
		return userRepo.findAll();
	}
	
	@CacheEvict(value = "User", allEntries = true)
	public User saveUser(User user) {
		return userRepo.save(user);
	}
	
	@CacheEvict(value = "User", allEntries = true)
    public User updateUser(Integer id, User user) {
        user.setId(id);
        return userRepo.save(user);
    }

    @CacheEvict(value = "User", allEntries = true)
    public void deleteUser(Integer id) {
        userRepo.deleteById(id);
    }
}