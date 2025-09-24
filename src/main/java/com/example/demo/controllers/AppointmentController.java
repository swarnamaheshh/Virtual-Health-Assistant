package com.example.demo.controllers;

import com.example.demo.model.Appointment;
import com.example.demo.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "*")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    // Book appointment
    @PostMapping("/book/{doctorId}")
    public Appointment bookAppointment(@PathVariable Long doctorId, @RequestBody Appointment appointment) {
        return appointmentService.bookAppointment(doctorId, appointment);
    }

    // Get all appointments
    @GetMapping("/all")
    public List<Appointment> getAppointments() {
        return appointmentService.getAllAppointments();
    }

    // Cancel appointment
    @DeleteMapping("/cancel/{id}")
    public void cancelAppointment(@PathVariable Long id) {
        appointmentService.cancelAppointment(id);
    }
}
