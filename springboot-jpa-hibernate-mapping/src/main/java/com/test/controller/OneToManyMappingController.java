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

import com.test.model.onetomany.bidirection.Department;
import com.test.service.OneToManyMappingService;

@RestController
@RequestMapping("/oneToMany")
public class OneToManyMappingController {

	@Autowired
	private OneToManyMappingService deptService;
	
	@GetMapping("/unidirection/getAll")
	public ResponseEntity<List<Department>> getUniDirDepartment() {
		List<Department> departments = deptService.getUniDirAll();
		if(departments == null ) {
			return new ResponseEntity<List<Department>>(departments,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<Department>>(departments,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/unidirection/saveDept")
	public ResponseEntity<Department> saveUniDirDepartment(@RequestBody Department department) {
		if(department == null) {
			return new ResponseEntity<Department>(HttpStatus.BAD_REQUEST);
		}
		Department newDept = deptService.saveUniDirDept(department);
		return new ResponseEntity<Department>(newDept,HttpStatus.CREATED);
	}
	
	@GetMapping("/bidirection/getAll")
	public ResponseEntity<List<com.test.model.onetomany.bidirection.Employee>> getBiDirEmployees() {
		List<com.test.model.onetomany.bidirection.Employee> employees = deptService.getBiDirAll();
		if(employees == null ) {
			return new ResponseEntity<List<com.test.model.onetomany.bidirection.Employee>>(employees,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<com.test.model.onetomany.bidirection.Employee>>(employees,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/bidirection/saveDept")
	public ResponseEntity<com.test.model.onetomany.bidirection.Employee> saveBiDirEmployee(@RequestBody com.test.model.onetomany.bidirection.Employee emp) {
		if(emp == null) {
			return new ResponseEntity<com.test.model.onetomany.bidirection.Employee>(HttpStatus.BAD_REQUEST);
		}
		com.test.model.onetomany.bidirection.Employee newEmp = deptService.saveBiDirDept(emp);
		return new ResponseEntity<com.test.model.onetomany.bidirection.Employee>(newEmp,HttpStatus.CREATED);
	}
	
}
