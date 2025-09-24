package com.example.demo.service;

import com.example.demo.model.UserAccess;
import com.example.demo.repository.UserAccessRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserAccessService {

    @Autowired
    private UserAccessRepository accessRepository;

    public void logAccess(String username, String module, Object data) {
        // Skip logging if username is null or empty
        if (username == null || username.isEmpty()) return;

        try {
            UserAccess access = new UserAccess();
            access.setUsername(username);
            access.setModule(module);

            // Convert object to string safely without Gson
            access.setDataSnapshot(data.toString());

            access.setAccessTime(LocalDateTime.now());

            accessRepository.save(access);
        } catch (Exception e) {
            // Safe: logs error but does not crash the controller
            System.err.println("Failed to log user access: " + e.getMessage());
        }
    }
}
