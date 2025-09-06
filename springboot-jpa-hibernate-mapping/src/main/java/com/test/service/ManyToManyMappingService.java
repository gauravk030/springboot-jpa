package com.test.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.test.model.manytomany.unidirection.Student;
import com.test.repository.manytomany.bidirection.StudentBiDirRepository;
import com.test.repository.manytomany.unidirection.StudentUniDirRepository;


@Service
public class ManyToManyMappingService{
	
	@Autowired
	private StudentUniDirRepository studentUniDirRepository;
	
	@Autowired
	private StudentBiDirRepository studentBiDirRepository;
		
	// Unidirectional
	public List<Student> getUniDirAll(){
		return studentUniDirRepository.findAll();
	}
	
	public Student saveUniDirStudent(Student student) {
		return studentUniDirRepository.save(student);
	}
	
	// Bidirectional
	public List<com.test.model.manytomany.bidirection.Student> getBiDirAll(){
		return studentBiDirRepository.findAll();
	}
	
	public com.test.model.manytomany.bidirection.Student saveBiDirStudent(com.test.model.manytomany.bidirection.Student student) {
		return studentBiDirRepository.save(student);
	}
}