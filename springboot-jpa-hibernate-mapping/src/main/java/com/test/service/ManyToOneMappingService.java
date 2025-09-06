package com.test.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.test.model.manytoone.unidirection.Car;
import com.test.repository.manytoone.unidirection.CarRepository;


@Service
public class ManyToOneMappingService{
	
	@Autowired
	private CarRepository carRepository;
		
	// Unidirectional
	public List<Car> findCars(){
		return carRepository.findAll();
	}
	
	public Car saveCarDetail(Car department) {
		return carRepository.save(department);
	}

}