package com.my.test4.services;

import org.springframework.stereotype.Service;

import com.my.test4.model.User;

@Service
public class UserService {
    
     public User getUserById(Long id) {
        // Dummy data for testing
        return new User(id, "User" + id);
    }
}
