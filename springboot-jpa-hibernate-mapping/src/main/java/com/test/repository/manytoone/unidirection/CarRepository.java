package com.test.repository.manytoone.unidirection;

import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.manytoone.unidirection.Car;

public interface CarRepository extends JpaRepository<Car, Long> {
	
	//Optional<Car> findCarByRegNo(String regNo);
}