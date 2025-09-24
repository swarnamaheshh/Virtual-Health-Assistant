package com.example.demo.controllers;

import com.example.demo.model.Medical;
import com.example.demo.repository.MedicalRepository;
import com.example.demo.service.UserAccessService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

@Component
public class MedicalLoader implements CommandLineRunner {

    private final MedicalRepository medicalRepository;
    private final UserAccessService userAccessService;

    public MedicalLoader(MedicalRepository medicalRepository,
                         UserAccessService userAccessService) {
        this.medicalRepository = medicalRepository;
        this.userAccessService = userAccessService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (medicalRepository.count() == 0) {

            Medical m1 = new Medical(
                    "Swarna A M",
                    "MR2025072701",
                    LocalDate.of(2025, 7, 27),
                    "Fever, Cough, Headache",
                    "Mild Viral Infection",
                    "Paracetamol 500mg, Cough Syrup",
                    LocalDate.of(2025, 8, 2),
                    "Continue medication for 5 days. Ensure proper hydration and rest. Revisit if symptoms persist.",
                    Arrays.asList("scan1.png", "scan2.png")
            );

            Medical m2 = new Medical(
                    "John Doe",
                    "MR2025072702",
                    LocalDate.of(2025, 7, 28),
                    "Back Pain, Fatigue",
                    "Muscle Strain",
                    "Ibuprofen 400mg, Physical Therapy",
                    LocalDate.of(2025, 8, 4),
                    "Take rest and avoid heavy lifting. Follow-up if pain persists.",
                    Arrays.asList("scan3.png")
            );

            Medical m3 = new Medical(
                    "Jane Roe",
                    "MR2025072703",
                    LocalDate.of(2025, 7, 29),
                    "Shortness of Breath, Chest Tightness",
                    "Mild Asthma",
                    "Inhaler as needed, Monitor symptoms",
                    LocalDate.of(2025, 8, 5),
                    "Use inhaler when required. Visit emergency if breathing worsens.",
                    Arrays.asList("scan4.png", "scan5.png")
            );

            // Save to DB
            medicalRepository.saveAll(Arrays.asList(m1, m2, m3));

            // Log access
            userAccessService.logAccess("system", "Medical", m1);
            userAccessService.logAccess("system", "Medical", m2);
            userAccessService.logAccess("system", "Medical", m3);

            System.out.println("✅ Sample Medical records loaded and logged into UserAccess.");
        }
    }
}
