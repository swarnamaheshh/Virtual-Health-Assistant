package com.example.demo.service;

import com.example.demo.model.Doctor;
import com.example.demo.repository.DoctorRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // Automatically preload doctors when app starts
    @PostConstruct
    public void loadDoctors() {
        if (doctorRepository.count() == 0) {
            doctorRepository.save(new Doctor("Dr. Anita", "Dermatology", "Fortis Hospital"));
            doctorRepository.save(new Doctor("Dr. Ramesh", "Cardiology", "Apollo Hospital"));
            doctorRepository.save(new Doctor("Dr. Priya", "Neurology", "Max Hospital"));
            doctorRepository.save(new Doctor("Dr. Karthik", "Orthopedics", "Aster Hospital"));
            doctorRepository.save(new Doctor("Dr. Meena", "Pediatrics", "Manipal Hospital"));
        }
    }
}
