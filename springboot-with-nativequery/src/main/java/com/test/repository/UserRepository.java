package com.test.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.test.model.User;

import jakarta.transaction.Transactional;

public interface UserRepository extends JpaRepository<User, Integer> {

	Optional<User> findUserByName(String name);
	
	@Transactional
    @Query(value = "SELECT * FROM users WHERE user_name = ?1", nativeQuery = true)
    User findByNameNative(String name);

	//Return Projection
    @Transactional
    @Query(value = "SELECT user_id, user_name FROM users", nativeQuery = true)
    List<Object[]> findIdAndName();

    @Modifying
    @Transactional
    @Query(value = "UPDATE users SET user_name = ?2 WHERE user_id = ?1", nativeQuery = true)
    void updateUserName(Integer id, String name);
}