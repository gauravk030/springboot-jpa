package com.test.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import com.test.model.AuditLog;
import com.test.repository.AuditLogRepository;


@Service
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    // Always create a new transaction just for audit
    /*
	 * Here, only logging uses REQUIRES_NEW (intentional).
	 * Business logic stays under a single transaction for atomicity.
	 */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void log(String action, String username, String details) {
        AuditLog log = new AuditLog(action, username, details);
        auditLogRepository.save(log);
    }
}
