package com.example.servicesystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.servicesystem.model.Feedback;
import com.example.servicesystem.repository.FeedbackRepository;

@RestController
@CrossOrigin
public class FeedbackController {

    @Autowired
    private FeedbackRepository repo;

    @PostMapping("/feedback")
    public Feedback saveFeedback(@RequestBody Feedback feedback) {
        return repo.save(feedback);
    }
}