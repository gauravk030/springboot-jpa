package com.test.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.test.model.Report;
import com.test.repository.ReportRepository;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    // MUST NOT run in a transaction
    @Transactional(propagation = Propagation.NEVER)
    public void generateReport(String title) {
        Report report = new Report();
        report.setTitle(title);
        report.setStatus("Generated");
        reportRepository.save(report);  // executed in auto-commit mode

        System.out.println("Report generated without transaction: " + title);
    }
}