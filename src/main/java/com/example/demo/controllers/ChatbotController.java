package com.example.demo.controllers;

import com.example.demo.service.UserAccessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/chatbot")
@CrossOrigin(origins = "*")
public class ChatbotController {

    @Autowired
    private UserAccessService userAccessService;

    // POST: send message to chatbot and get response
    @PostMapping("/ask")
    public Map<String, String> askChatbot(@RequestBody Map<String, String> request,
                                          @RequestParam(required = false) String username) {

        String userMessage = request.get("message");
        String botResponse = getDefaultResponse(userMessage);

        // Log user access
        if (username != null && !username.isEmpty()) {
            userAccessService.logAccess(username, "Chatbot", userMessage);
        }

        Map<String, String> response = new HashMap<>();
        response.put("userMessage", userMessage);
        response.put("botResponse", botResponse);

        return response;
    }

    // Simple default health-related responses
    private String getDefaultResponse(String message) {
        if (message == null || message.trim().isEmpty()) {
            return "Please type something so I can help you.";
        }

        String msg = message.toLowerCase();

        if (msg.contains("hi") || msg.contains("hello")) {
            return "Hi there! How can I help you with your health today?";
        } else if (msg.contains("appointment")) {
            return "You can book an appointment from the Appointment section in your dashboard.";
        } else if (msg.contains("report") || msg.contains("health")) {
            return "You can view your health reports in the Health Report section.";
        } else if (msg.contains("fever")) {
            return "If you have a fever, make sure to drink fluids and rest. If it persists, consult a doctor.";
        } else {
            return "I am here to assist with health queries. Could you be more specific?";
        }
    }
}
