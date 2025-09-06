package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.model.manytoone.unidirection.Car;
import com.test.service.ManyToOneMappingService;

@RestController
@RequestMapping("/manyToOne")
public class ManyToOneMappingController {

	@Autowired
	private ManyToOneMappingService carService;
	
	@GetMapping("/unidirection/findCars")
	public ResponseEntity<List<Car>> findCars() {
		List<Car> cars = carService.findCars();
		if(cars == null ) {
			return new ResponseEntity<List<Car>>(cars,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<Car>>(cars,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/unidirection/saveCarDetail")
	public ResponseEntity<Car> saveCarDetail(@RequestBody Car car) {
		if(car == null) {
			return new ResponseEntity<Car>(HttpStatus.BAD_REQUEST);
		}
		Car newCar = carService.saveCarDetail(car);
		return new ResponseEntity<Car>(newCar,HttpStatus.CREATED);
	}

}
