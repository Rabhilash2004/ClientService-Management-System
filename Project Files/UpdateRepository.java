package com.example.servicesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.servicesystem.model.Update;

public interface UpdateRepository extends JpaRepository<Update, Long> {
}