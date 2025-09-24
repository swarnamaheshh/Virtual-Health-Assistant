package com.example.demo.service;

import com.example.demo.model.HealthReport;
import com.example.demo.repository.HealthReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HealthReportService {

    private final HealthReportRepository repo;

    public HealthReportService(HealthReportRepository repo) {
        this.repo = repo;
    }

    public List<HealthReport> getAllReports() {
        return repo.findAll();
    }

    public HealthReport saveReport(HealthReport report) {
        return repo.save(report);
    }
}
