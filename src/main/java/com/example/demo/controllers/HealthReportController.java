package com.example.demo.controllers;

import com.example.demo.model.HealthReport;
import com.example.demo.repository.HealthReportRepository;
import com.example.demo.service.UserAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/healthreports")
@CrossOrigin(origins = "*")  // allow frontend requests
public class HealthReportController {

    @Autowired
    private HealthReportRepository healthReportRepository;

    @Autowired
    private UserAccessService userAccessService; // Added for logging

    // GET all health reports
    @GetMapping
    public List<HealthReport> getAllReports(@RequestParam(required = false) String username) {
        List<HealthReport> reports = healthReportRepository.findAll();

        // Log user access safely
        if (username != null && !username.isEmpty()) {
            userAccessService.logAccess(username, "HealthReport", reports);
        }

        return reports;
    }

    // GET a report by ID
    @GetMapping("/{id}")
    public Optional<HealthReport> getReportById(@PathVariable Long id,
                                                @RequestParam(required = false) String username) {
        Optional<HealthReport> report = healthReportRepository.findById(id);

        // Log access for this single report
        report.ifPresent(r -> {
            if (username != null && !username.isEmpty()) {
                userAccessService.logAccess(username, "HealthReport", r);
            }
        });

        return report;
    }

    // POST a new health report
    @PostMapping
    public HealthReport createReport(@RequestBody HealthReport report) {
        return healthReportRepository.save(report);
    }

    // PUT to update a report
    @PutMapping("/{id}")
    public HealthReport updateReport(@PathVariable Long id, @RequestBody HealthReport updatedReport) {
        return healthReportRepository.findById(id).map(report -> {
            report.setPatientName(updatedReport.getPatientName());
            report.setReportType(updatedReport.getReportType());
            report.setReportDate(updatedReport.getReportDate());
            report.setStatus(updatedReport.getStatus());
            return healthReportRepository.save(report);
        }).orElseGet(() -> {
            updatedReport.setId(id);
            return healthReportRepository.save(updatedReport);
        });
    }

    // DELETE a report by ID
    @DeleteMapping("/{id}")
    public String deleteReport(@PathVariable Long id) {
        healthReportRepository.deleteById(id);
        return "Report with ID " + id + " deleted successfully.";
    }
}
