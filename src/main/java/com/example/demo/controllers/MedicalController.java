package com.example.demo.controllers;

import com.example.demo.model.Medical;
import com.example.demo.service.MedicalService;
import com.example.demo.service.UserAccessService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/medical")
@CrossOrigin(origins = "*")
public class MedicalController {

    private final MedicalService service;
    private final UserAccessService accessService;

    // Folder to save uploaded scans
    private static final String UPLOAD_DIR = "uploaded_scans/";

    public MedicalController(MedicalService service, UserAccessService accessService) {
        this.service = service;
        this.accessService = accessService;
    }

    // ---------- PAGE NAVIGATION ----------
    @GetMapping
    public String medicalPage() {
        return "redirect:/medical.html";
    }

    // ---------- REST APIs ----------

    @ResponseBody
    @GetMapping("/all")
    public List<Medical> getAllMedical(@RequestParam(defaultValue = "guest") String username) {
        List<Medical> medicals = service.getAllMedical();
        accessService.logAccess(username, "Medical", medicals);
        return medicals;
    }

    @ResponseBody
    @PostMapping("/add")
    public Medical addMedical(@RequestBody Medical medical,
                              @RequestParam(defaultValue = "guest") String username) {
        Medical saved = service.saveMedical(medical);
        accessService.logAccess(username, "Medical", saved);
        return saved;
    }

    // ---------- Upload scans for a specific medical record ----------
    @ResponseBody
    @PostMapping("/{medicalId}/uploadScans")
    public ResponseEntity<String> uploadScans(@PathVariable Long medicalId,
                                              @RequestParam("files") MultipartFile[] files) {
        Medical medical = service.getMedicalById(medicalId);
        if (medical == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Medical record not found with ID: " + medicalId);
        }

        List<String> uploadedFiles = medical.getUploadedScans();
        if (uploadedFiles == null) uploadedFiles = new ArrayList<>();

        try {
            for (MultipartFile file : files) {
                if (file.isEmpty()) continue;

                // Create folder if not exists
                File dir = new File(UPLOAD_DIR);
                if (!dir.exists()) dir.mkdirs();

                String filePath = UPLOAD_DIR + file.getOriginalFilename();
                File dest = new File(filePath);
                file.transferTo(dest);

                uploadedFiles.add(filePath);
            }

            medical.setUploadedScans(uploadedFiles);
            service.saveMedical(medical);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to upload files: " + e.getMessage());
        }

        return ResponseEntity.ok("Files uploaded successfully");
    }

    // ---------- Get scans of a medical record ----------
    @ResponseBody
    @GetMapping("/{medicalId}/scans")
    public ResponseEntity<List<String>> getScans(@PathVariable Long medicalId) {
        Medical medical = service.getMedicalById(medicalId);
        if (medical == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        List<String> uploadedFiles = medical.getUploadedScans();
        if (uploadedFiles == null) uploadedFiles = new ArrayList<>();
        return ResponseEntity.ok(uploadedFiles);
    }
}
