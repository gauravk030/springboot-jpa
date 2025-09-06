package com.test.repository.manytomany.unidirection;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.manytomany.unidirection.Student;

public interface StudentUniDirRepository extends JpaRepository<Student, Long> {
	
	Optional<Student> findStudentByName(String name);
}