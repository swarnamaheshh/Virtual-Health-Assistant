package com.example.demo.controllers;

import com.example.demo.model.Appointment;
import com.example.demo.model.Doctor;
import com.example.demo.repository.AppointmentRepository;
import com.example.demo.repository.DoctorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadAppointments(DoctorRepository doctorRepository, AppointmentRepository appointmentRepository) {
        return args -> {
            if (appointmentRepository.count() == 0) {
                List<Doctor> doctors = doctorRepository.findAll();
                if (!doctors.isEmpty()) {
                    for (int i = 0; i < doctors.size(); i++) {
                        Doctor doctor = doctors.get(i);
                        // Create 2 sample appointments per doctor
                        appointmentRepository.save(new Appointment(
                                "Patient " + (i*2+1),
                                LocalDateTime.now().plusDays(i),
                                doctor
                        ));
                        appointmentRepository.save(new Appointment(
                                "Patient " + (i*2+2),
                                LocalDateTime.now().plusDays(i).plusHours(2),
                                doctor
                        ));
                    }
                }
            }
        };
    }
}
