package com.test.repository;

import java.util.List;
import com.test.model.User;

public interface UserRepositoryCustom  {
	 List<User> findUsersByNameCriteria(String name);
}
