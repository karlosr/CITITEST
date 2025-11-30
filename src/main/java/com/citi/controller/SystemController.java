package com.citi.controller;

import com.codility.repository.UserRepository;
import com.codility.repository.AuthorRepository;
import com.codility.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/system")
public class SystemController {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private AuthorRepository authorRepository;
    
    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/info")
    public Map<String, Object> getSystemInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("database", "H2 Database");
        info.put("status", "Activa");
        info.put("entities", Map.of(
            "users", userRepository.count(),
            "authors", authorRepository.count(),
            "tasks", taskRepository.count()
        ));
        info.put("cache", Map.of(
            "enabled", true,
            "caches", new String[]{"users", "authors", "tasks"}
        ));
        return info;
    }
    
    @GetMapping("/health")
    public Map<String, String> getHealthStatus() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("database", "Connected");
        health.put("cache", "Active");
        return health;
    }
}