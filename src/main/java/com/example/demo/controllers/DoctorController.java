package com.example.demo.controllers;

import com.example.demo.model.Doctor;
import com.example.demo.service.DoctorService;
import com.example.demo.service.UserAccessService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
@CrossOrigin(origins = "*")
public class DoctorController {

    private final DoctorService doctorService;
    private final UserAccessService accessService;

    public DoctorController(DoctorService doctorService, UserAccessService accessService) {
        this.doctorService = doctorService;
        this.accessService = accessService;
    }

    @GetMapping("/all")
    public List<Doctor> getDoctors(@RequestParam(defaultValue = "guest") String username) {
        List<Doctor> doctors = doctorService.getAllDoctors();
        accessService.logAccess(username, "Doctor", doctors);
        return doctors;
    }
}
