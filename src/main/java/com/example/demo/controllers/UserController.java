package com.example.demo.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/user-dashboard")
    public String getUserDashboard() {
        return "user-dashboard"; // resolves to templates/user-dashboard.html
    }
}
