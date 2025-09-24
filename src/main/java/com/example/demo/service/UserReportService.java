package com.example.demo.service;

import com.example.demo.model.UserReport;
import com.example.demo.repository.UserReportRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserReportService {

    private final UserReportRepository repository;

    public UserReportService(UserReportRepository repository) {
        this.repository = repository;
    }

    public List<UserReport> getAllReports() {
        return repository.findAll();
    }

    public UserReport saveReport(UserReport report) {
        return repository.save(report);
    }
}
