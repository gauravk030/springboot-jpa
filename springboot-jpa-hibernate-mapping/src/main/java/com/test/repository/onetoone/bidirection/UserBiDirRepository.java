package com.test.repository.onetoone.bidirection;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserBiDirRepository extends JpaRepository<com.test.model.onetoone.bidirection.User, Integer> {
	
	Optional<com.test.model.onetoone.bidirection.User> findUserByName(String name);
}