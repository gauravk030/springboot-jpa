package com.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {
	
}
