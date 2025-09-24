package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "medical")
public class Medical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;

    @Column(unique = true)
    private String reportId;

    private LocalDate date;

    @Column(length = 1000)
    private String symptoms;

    private String diagnosis;

    @Column(length = 1000)
    private String prescription;

    private LocalDate nextCheckup;

    @Column(length = 2000)
    private String doctorNotes;

    // ---------------- Uploaded scans ----------------
    
    @ElementCollection
    @CollectionTable(
        name = "medical_scans", 
        joinColumns = @JoinColumn(name = "medical_id")
    )
    @Column(name = "scan_filename", length = 500)
    private List<String> uploadedScans;

    // ---------------- Constructors ----------------
    public Medical() {}

    public Medical(String patientName, String reportId, LocalDate date, String symptoms, 
                   String diagnosis, String prescription, LocalDate nextCheckup, 
                   String doctorNotes, List<String> uploadedScans) {
        this.patientName = patientName;
        this.reportId = reportId;
        this.date = date;
        this.symptoms = symptoms;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.nextCheckup = nextCheckup;
        this.doctorNotes = doctorNotes;
        this.uploadedScans = uploadedScans;
    }

    // ---------------- Getters & Setters ----------------
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getReportId() { return reportId; }
    public void setReportId(String reportId) { this.reportId = reportId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }

    public String getPrescription() { return prescription; }
    public void setPrescription(String prescription) { this.prescription = prescription; }

    public LocalDate getNextCheckup() { return nextCheckup; }
    public void setNextCheckup(LocalDate nextCheckup) { this.nextCheckup = nextCheckup; }

    public String getDoctorNotes() { return doctorNotes; }
    public void setDoctorNotes(String doctorNotes) { this.doctorNotes = doctorNotes; }

    public List<String> getUploadedScans() { return uploadedScans; }
    public void setUploadedScans(List<String> uploadedScans) { this.uploadedScans = uploadedScans; }
}
