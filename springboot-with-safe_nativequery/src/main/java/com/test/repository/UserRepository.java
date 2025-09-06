package com.test.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.test.model.User;
import jakarta.transaction.Transactional;

public interface UserRepository extends JpaRepository<User, Integer> {

	Optional<User> findUserByName(String name);
	
	@Query("SELECT u FROM User u WHERE u.name = :name")
    User findByEmail(@Param("name") String name);
	
	@Transactional
    @Query(value = "SELECT * FROM users WHERE user_name = :name", nativeQuery = true)
    User findByNameNative(String name);
}