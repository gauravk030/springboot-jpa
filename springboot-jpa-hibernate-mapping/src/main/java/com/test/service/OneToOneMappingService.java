package com.test.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.model.onetoone.unidirection.User;
import com.test.repository.onetoone.bidirection.UserBiDirRepository;
import com.test.repository.onetoone.unidirection.UserUniDirRepository;


@Service
public class OneToOneMappingService{
	
	@Autowired
	private UserUniDirRepository userUniDirRepository;
	
	@Autowired
	private UserBiDirRepository userBiDirRepository;
		
	public List<User> getUniDirAll(){
		return userUniDirRepository.findAll();
	}
	
	public User saveUniDirUser(User user) {
		return userUniDirRepository.save(user);
	}
	
	public List<com.test.model.onetoone.bidirection.User> getBiDirAll(){
		return userBiDirRepository.findAll();
	}
	
	public com.test.model.onetoone.bidirection.User saveBiDirUser(com.test.model.onetoone.bidirection.User user) {
		return userBiDirRepository.save(user);
	}
}