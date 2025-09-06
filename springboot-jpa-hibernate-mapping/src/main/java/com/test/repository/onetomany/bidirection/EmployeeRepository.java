package com.test.repository.onetomany.bidirection;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.onetomany.bidirection.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {
	
	Optional<Employee> findEmployeeByName(String name);
}