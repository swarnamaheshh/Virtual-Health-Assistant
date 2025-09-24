package com.example.demo.controllers;

import com.example.demo.service.UserAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/symptomchecker")
@CrossOrigin(origins = "*")
public class SymptomCheckerController {

    @Autowired
    private UserAccessService userAccessService;

    @PostMapping("/check")
    public Map<String, String> checkSymptoms(@RequestBody Map<String, String> request,
                                             @RequestParam(required = false) String username) {

        String symptoms = request.get("symptoms");
        String advice = getAdvice(symptoms);

        if (username != null && !username.isEmpty()) {
            userAccessService.logAccess(username, "SymptomChecker", symptoms);
        }

        Map<String, String> response = new HashMap<>();
        response.put("symptoms", symptoms);
        response.put("advice", advice);

        return response;
    }

    private String getAdvice(String symptoms) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            return "Please enter your symptoms so I can suggest something.";
        }

        String s = symptoms.toLowerCase();

        if (s.contains("cough") && s.contains("fever")) {
            return "You might have a cold or flu. Drink warm fluids, rest well, and consult a doctor if it persists.";
        } else if (s.contains("headache")) {
            return "Rest in a quiet dark room and stay hydrated. If pain is severe, consult a doctor.";
        } else if (s.contains("stomach")) {
            return "Eat light meals, stay hydrated. If symptoms last more than 24 hours, see a doctor.";
        } else {
            return "Please monitor your symptoms and consult a doctor if they worsen.";
        }
    }
}
