package com.example.servicesystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.servicesystem.model.Update;
import com.example.servicesystem.repository.UpdateRepository;

@RestController
@CrossOrigin
public class UpdateController {

    @Autowired
    private UpdateRepository repo;

    @PostMapping("/update")
    public Update addUpdate(@RequestBody Update update) {
        return repo.save(update);
    }
}