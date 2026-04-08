package com.example.servicesystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.servicesystem.model.Assignment;
import com.example.servicesystem.model.Request;
import com.example.servicesystem.repository.AssignmentRepository;
import com.example.servicesystem.repository.RequestRepository;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
public class AssignmentController {

    @Autowired
    private AssignmentRepository repo;

    @Autowired
    private RequestRepository requestRepo;

    // 🔥 ASSIGN TASK (MANAGER / ASSISTANT)
    @PostMapping("/assign")
    public Assignment assignTask(@RequestBody Assignment assignment) {

        Assignment existing = repo.findAll()
                .stream()
                .filter(a -> a.getRequestId().equals(assignment.getRequestId()))
                .findFirst()
                .orElse(null);

        if(existing != null){

            if(assignment.getAssistantId() != null){
                existing.setAssistantId(assignment.getAssistantId());
            }

            if(assignment.getEmployeeId() != null){
                existing.setEmployeeId(assignment.getEmployeeId());
            }

            existing.setStatus("Assigned");

            return repo.save(existing);
        }

        assignment.setStatus("Assigned");

        Request req = requestRepo.findById(assignment.getRequestId()).orElse(null);
        if(req != null){
            req.setStatus("Assigned");
            requestRepo.save(req);
        }

        return repo.save(assignment);
    }

    // ✅ ALL ASSIGNMENTS
    @GetMapping("/assignments")
    public List<Assignment> getAll(){
        return repo.findAll();
    }

    // ✅ ASSISTANT VIEW
    @GetMapping("/assistant/{id}")
    public List<Assignment> getByAssistant(@PathVariable Long id){
        return repo.findAll()
                .stream()
                .filter(a -> id.equals(a.getAssistantId()))
                .toList();
    }

    // 🔥 ✅ EMPLOYEE VIEW (ONLY HERE — NO DUPLICATE)
    @GetMapping("/employee/{id}")
    public List<Assignment> getByEmployee(@PathVariable Long id){
        return repo.findAll()
                .stream()
                .filter(a -> id.equals(a.getEmployeeId()))
                .toList();
    }
}