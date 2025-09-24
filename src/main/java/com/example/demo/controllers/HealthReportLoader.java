package com.example.demo.controllers;

import com.example.demo.model.HealthReport;
import com.example.demo.repository.HealthReportRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HealthReportLoader implements CommandLineRunner {

    private final HealthReportRepository healthReportRepository;

    public HealthReportLoader(HealthReportRepository healthReportRepository) {
        this.healthReportRepository = healthReportRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (healthReportRepository.count() == 0) {
            healthReportRepository.save(new HealthReport("Riya Sharma", "Blood Test", "2025-07-25", "Normal"));
            healthReportRepository.save(new HealthReport("Aarav Mehta", "X-ray", "2025-07-26", "Abnormal"));
            healthReportRepository.save(new HealthReport("Diya Kapoor", "ECG", "2025-07-20", "Normal"));
            healthReportRepository.save(new HealthReport("Vivaan Singh", "CT Scan", "2025-07-15", "Follow-up"));
            System.out.println("Sample HealthReports loaded into DB.");
        }
    }
}
