package com.example.demo.controllers;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "*")
public class ProfileController {

    @Autowired
    private UserRepository userRepository;

    // ✅ Update profile
    @PutMapping("/update")
    public User updateProfile(@RequestBody User updatedUser) {
        Optional<User> existing = userRepository.findByEmail(updatedUser.getEmail());
        if (existing.isPresent()) {
            User user = existing.get();
            user.setUsername(updatedUser.getUsername());
            if (updatedUser.getPassword() != null && !updatedUser.getPassword().isBlank()) {
                user.setPassword(updatedUser.getPassword()); // ⚠ plain text for now
            }
            return userRepository.save(user);
        } else {
            throw new RuntimeException("User not found with email: " + updatedUser.getEmail());
        }
    }

    // ✅ Get profile by email
    @GetMapping("/{email}")
    public User getProfile(@PathVariable String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found with email: " + email));
    }
}
