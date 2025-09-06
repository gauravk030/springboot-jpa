package com.test.repository.manytomany.bidirection;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.manytomany.bidirection.Student;

public interface StudentBiDirRepository extends JpaRepository<Student, Long> {
	
	Optional<Student> findStudentByName(String name);
}