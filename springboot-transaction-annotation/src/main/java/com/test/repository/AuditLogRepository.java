package com.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.test.model.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}
