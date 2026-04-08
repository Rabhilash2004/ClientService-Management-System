package com.example.servicesystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.servicesystem.repository.UserRepository;
import com.example.servicesystem.model.User;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository repo;

    // 🔐 REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {

        User existing = repo.findByEmail(user.getEmail());

        if(existing != null){
            throw new RuntimeException("Email already registered");
        }

        return repo.save(user);
    }

    // 🔐 LOGIN
    @PostMapping("/login")
    public User login(@RequestBody User user) {

        User existing = repo.findByEmail(user.getEmail());

        if(existing == null){
            throw new RuntimeException("User not found");
        }

        if(!existing.getPassword().equals(user.getPassword())){
            throw new RuntimeException("Wrong password");
        }

        return existing;
    }

    // 👨‍💼 GET ALL ASSISTANTS
    @GetMapping("/assistants")
    public List<User> getAssistants() {
        return repo.findAll()
                .stream()
                .filter(u -> "assistant".equalsIgnoreCase(u.getRole()))
                .collect(Collectors.toList());
    }

    // 👷 GET ALL EMPLOYEES
    @GetMapping("/employees")
    public List<User> getEmployees() {
        return repo.findAll()
                .stream()
                .filter(u -> "employee".equalsIgnoreCase(u.getRole()))
                .collect(Collectors.toList());
    }
}