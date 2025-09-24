package com.example.demo.controllers;

import com.example.demo.model.Doctor;
import com.example.demo.repository.DoctorRepository;
import com.example.demo.service.UserAccessService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DoctorLoader implements CommandLineRunner {

    private final DoctorRepository doctorRepository;
    private final UserAccessService userAccessService;

    public DoctorLoader(DoctorRepository doctorRepository,
                        UserAccessService userAccessService) {
        this.doctorRepository = doctorRepository;
        this.userAccessService = userAccessService;
    }

    @Override
    public void run(String... args) throws Exception {
        if (doctorRepository.count() == 0) {
            Doctor d1 = new Doctor("Dr. Arjun Verma", "Cardiologist", "Apollo Hospital");
            Doctor d2 = new Doctor("Dr. Neha Kapoor", "Neurologist", "Fortis Hospital");
            Doctor d3 = new Doctor("Dr. Rohan Mehta", "General Physician", "AIIMS");

            doctorRepository.save(d1);
            doctorRepository.save(d2);
            doctorRepository.save(d3);

            // Log to UserAccess
            userAccessService.logAccess("system", "Doctor", d1);
            userAccessService.logAccess("system", "Doctor", d2);
            userAccessService.logAccess("system", "Doctor", d3);

            System.out.println("Sample Doctors loaded and logged into UserAccess.");
        }
    }
}
