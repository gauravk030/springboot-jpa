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

import com.test.model.manytomany.unidirection.Student;
import com.test.service.ManyToManyMappingService;

@RestController
@RequestMapping("/manyToMany")
public class ManyToManyMappingController {

	@Autowired
	private ManyToManyMappingService studentService;
	
	@GetMapping("/unidirection/getAll")
	public ResponseEntity<List<Student>> getUniDirUsers() {
		List<Student> students = studentService.getUniDirAll();
		if(students == null ) {
			return new ResponseEntity<List<Student>>(students,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<Student>>(students,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/unidirection/saveStudent")
	public ResponseEntity<Student> saveUniDirStudent(@RequestBody Student student) {
		if(student == null) {
			return new ResponseEntity<Student>(HttpStatus.BAD_REQUEST);
		}
		Student newStudent = studentService.saveUniDirStudent(student);
		return new ResponseEntity<Student>(newStudent,HttpStatus.CREATED);
	}
	
	@GetMapping("/bidirection/getAll")
	public ResponseEntity<List<com.test.model.manytomany.bidirection.Student>> getBiDirUsers() {
		List<com.test.model.manytomany.bidirection.Student> students = studentService.getBiDirAll();
		if(students == null ) {
			return new ResponseEntity<List<com.test.model.manytomany.bidirection.Student>>(students,HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<List<com.test.model.manytomany.bidirection.Student>>(students,HttpStatus.FOUND);
	}
	
	// Read Form data to save into DB
	@PostMapping("/bidirection/saveStudent")
	public ResponseEntity<com.test.model.manytomany.bidirection.Student> saveBiDirStudent(@RequestBody com.test.model.manytomany.bidirection.Student student) {
		if(student == null) {
			return new ResponseEntity<com.test.model.manytomany.bidirection.Student>(HttpStatus.BAD_REQUEST);
		}
		com.test.model.manytomany.bidirection.Student newStudent = studentService.saveBiDirStudent(student);
		return new ResponseEntity<com.test.model.manytomany.bidirection.Student>(newStudent,HttpStatus.CREATED);
	}
	
}
