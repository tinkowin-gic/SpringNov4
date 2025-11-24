package com.my.test4.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    
     @GetMapping("/")
    public String home() {
        return "Welcome! Go to /api/user or /api/admin";
    }

    @GetMapping("/api/user")
    public String userAccess() {
        return "Hello USER! You can access user resources.";
    }

    @GetMapping("/api/admin")
    public String adminAccess() {
        return "Hello ADMIN! You can access admin resources.";
    }
}
