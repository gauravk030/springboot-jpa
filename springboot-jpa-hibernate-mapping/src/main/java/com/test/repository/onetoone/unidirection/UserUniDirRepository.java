package com.test.repository.onetoone.unidirection;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.test.model.onetoone.unidirection.User;

public interface UserUniDirRepository extends JpaRepository<User, Integer> {
	
	Optional<User> findUserByName(String name);
}