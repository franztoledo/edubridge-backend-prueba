package com.upc.edubridge.controller;

import com.upc.edubridge.dto.DashboardSummary;
import com.upc.edubridge.model.Student;
import com.upc.edubridge.repository.StudentRepository;
import com.upc.edubridge.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // NUEVO: Endpoint para el dashboard
    @GetMapping("/dashboard")
    public DashboardSummary getDashboard() {
        return dashboardService.getSummary();
    }
}


