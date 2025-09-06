package com.test.repository.onetomany.unidirection;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.onetomany.bidirection.Department;

public interface DempartmentRepository extends JpaRepository<Department, Long> {
	
	Optional<Department> findDepartmentByName(String name);
}