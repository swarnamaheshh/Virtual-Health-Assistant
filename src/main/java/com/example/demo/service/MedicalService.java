package com.example.demo.service;

import com.example.demo.model.Medical;
import com.example.demo.repository.MedicalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicalService {

    private final MedicalRepository repository;

    public MedicalService(MedicalRepository repository) {
        this.repository = repository;
    }

    // Get all medical records
    public List<Medical> getAllMedical() {
        return repository.findAll();
    }

    // Save a new medical record
    public Medical saveMedical(Medical medical) {
        return repository.save(medical);
    }

    // Get a medical record by ID
    public Medical getMedicalById(Long id) {
        Optional<Medical> optional = repository.findById(id);
        return optional.orElse(null); // returns null if not found
    }
}

