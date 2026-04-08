package com.example.servicesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.servicesystem.model.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
}