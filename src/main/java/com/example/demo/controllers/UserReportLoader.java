package com.example.demo.controllers;

import com.example.demo.model.UserReport;
import com.example.demo.repository.UserReportRepository;
import com.example.demo.service.UserAccessService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class UserReportLoader implements CommandLineRunner {

    private final UserReportRepository userReportRepository;
    private final UserAccessService userAccessService;

    public UserReportLoader(UserReportRepository userReportRepository,
                            UserAccessService userAccessService) {
        this.userReportRepository = userReportRepository;
        this.userAccessService = userAccessService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (userReportRepository.count() == 0) {
            // Parse Strings to LocalDate
            UserReport r1 = new UserReport("user1", "Headache Report", "Mild headache observed", LocalDate.parse("2025-07-28"));
            UserReport r2 = new UserReport("user2", "Diabetes Report", "Sugar levels are stable", LocalDate.parse("2025-08-01"));
            UserReport r3 = new UserReport("user3", "Heart Checkup", "No major issues", LocalDate.parse("2025-08-05"));

            userReportRepository.save(r1);
            userReportRepository.save(r2);
            userReportRepository.save(r3);

            // Log to UserAccess
            userAccessService.logAccess("system", "UserReport", r1);
            userAccessService.logAccess("system", "UserReport", r2);
            userAccessService.logAccess("system", "UserReport", r3);

            System.out.println("Sample UserReports loaded and logged into UserAccess.");
        }
    }
}
