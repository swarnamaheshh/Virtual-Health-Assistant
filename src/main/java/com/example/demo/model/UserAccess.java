package com.example.demo.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class UserAccess {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;      // user who accessed
    private String module;        // HealthReport, Doctor, etc.

    @Lob
    private String dataSnapshot;  // JSON or string of accessed data

    private LocalDateTime accessTime;

    // =================== Setters ===================
    public void setUsername(String username) {
        this.username = username;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public void setDataSnapshot(String dataSnapshot) {
        this.dataSnapshot = dataSnapshot;
    }

    public void setAccessTime(LocalDateTime accessTime) {
        this.accessTime = accessTime;
    }
    // ==============================================

    // =================== Optional Getters ===================
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getModule() {
        return module;
    }

    public String getDataSnapshot() {
        return dataSnapshot;
    }

    public LocalDateTime getAccessTime() {
        return accessTime;
    }
    // ========================================================
}
