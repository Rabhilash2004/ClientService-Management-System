package com.example.servicesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.servicesystem.model.Request;

public interface RequestRepository extends JpaRepository<Request, Long> {

    // 🔥 GET REQUESTS ASSIGNED TO EMPLOYEE
    List<Request> findByEmployeeId(Long employeeId);

}