package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "healthreport")
public class HealthReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String patientName;

    @Column(nullable = false)
    private String reportType;

    @Column(nullable = false)
    private String reportDate;

    @Column(nullable = false)
    private String status;

    public HealthReport() {}

    public HealthReport(String patientName, String reportType, String reportDate, String status) {
        this.patientName = patientName;
        this.reportType = reportType;
        this.reportDate = reportDate;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public String getReportDate() { return reportDate; }
    public void setReportDate(String reportDate) { this.reportDate = reportDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
