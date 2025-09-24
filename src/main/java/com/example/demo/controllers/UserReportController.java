package com.example.demo.controllers;

import com.example.demo.model.UserReport;
import com.example.demo.service.UserReportService;
import com.example.demo.service.UserAccessService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/userreport")
@CrossOrigin(origins = "*")
public class UserReportController {

    private final UserReportService service;
    private final UserAccessService accessService;

    public UserReportController(UserReportService service, UserAccessService accessService) {
        this.service = service;
        this.accessService = accessService;
    }

    // ---------- PAGE NAVIGATION ----------
    @GetMapping
    public String userReportPage() {
        return "redirect:/userreport.html";  
    }

    // ---------- REST APIs ----------
    @ResponseBody
    @GetMapping("/all")
    public List<UserReport> getReports(@RequestParam(defaultValue = "guest") String username) {
        List<UserReport> reports = service.getAllReports();
        accessService.logAccess(username, "UserReport", reports);
        return reports;
    }

    @ResponseBody
    @PostMapping("/add")
    public UserReport addReport(@RequestBody UserReport report,
                                @RequestParam(defaultValue = "guest") String username) {
        UserReport saved = service.saveReport(report);
        accessService.logAccess(username, "UserReport", saved);
        return saved;
    }
}
