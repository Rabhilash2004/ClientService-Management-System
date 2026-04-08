package com.example.servicesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.servicesystem.model.Assignment;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
}