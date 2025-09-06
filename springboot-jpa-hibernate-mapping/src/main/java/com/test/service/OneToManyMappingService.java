package com.test.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.test.model.onetomany.bidirection.Department;
import com.test.model.onetomany.bidirection.Employee;
import com.test.repository.onetomany.bidirection.EmployeeRepository;
import com.test.repository.onetomany.unidirection.DempartmentRepository;


@Service
public class OneToManyMappingService{
	
	@Autowired
	private DempartmentRepository deptRepository;
	
	@Autowired
	private EmployeeRepository empRepository;
		
	// Unidirectional
	public List<Department> getUniDirAll(){
		return deptRepository.findAll();
	}
	
	public Department saveUniDirDept(Department department) {
		return deptRepository.save(department);
	}
	
	// Bidirectional
	public List<Employee> getBiDirAll(){
		return empRepository.findAll();
	}
	
	public Employee saveBiDirDept(Employee user) {
		return empRepository.save(user);
	}
}