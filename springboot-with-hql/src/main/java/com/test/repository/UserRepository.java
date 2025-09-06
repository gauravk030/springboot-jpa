package com.test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.test.model.User;
import jakarta.transaction.Transactional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
	
	@Transactional
	@Query("FROM User")
	List<User> getAllUsers();
	
	@Modifying
	@Transactional
	@Query("UPDATE User u SET u.name = :name WHERE u.id = :id")
	int updateUser(Integer id,String name);
	
	@Modifying
	@Transactional
	@Query("DELETE FROM User u WHERE u.name = :name")
	int deleteUser(String name);
}