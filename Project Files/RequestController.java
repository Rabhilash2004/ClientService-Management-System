package com.example.servicesystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

import com.example.servicesystem.model.Request;
import com.example.servicesystem.repository.RequestRepository;

@RestController
@CrossOrigin(origins = "*")
public class RequestController {

    @Autowired
    private RequestRepository repo;

    // ✅ CREATE REQUEST
    @PostMapping("/request")
    public Request createRequest(@RequestBody Request req) {
        req.setStatus("New");
        return repo.save(req);
    }

    // ✅ GET ALL REQUESTS
    @GetMapping("/requests")
    public List<Request> getAllRequests() {
        return repo.findAll();
    }

    // ✅ UPDATE REQUEST (FIXED API)
    @PostMapping("/request/update")
    public ResponseEntity<?> updateTask(@RequestBody Map<String, Object> data){

        try {

            Long requestId = Long.valueOf(data.get("requestId").toString());
            String status = data.get("status").toString();
            String message = data.get("message").toString();

            Request req = repo.findById(requestId).orElse(null);

            if(req == null){
                return ResponseEntity.badRequest().body("Request not found");
            }

            req.setStatus(status);
            req.setDescription(message);

            repo.save(req);

            return ResponseEntity.ok(req);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Update failed: " + e.getMessage());
        }
    }
}