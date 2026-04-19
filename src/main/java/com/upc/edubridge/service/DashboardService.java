package com.upc.edubridge.service;

import com.upc.edubridge.dto.DashboardSummary;
import com.upc.edubridge.model.Student;
import com.upc.edubridge.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private StudentRepository studentRepository;

    public DashboardSummary getSummary() {
        List<Student> students = studentRepository.findAll();

        long total = students.size();

        double avg = students.stream()
                .mapToDouble(Student::getAverageGrade)
                .average()
                .orElse(0.0);

        long high = students.stream().filter(s -> "Alto Riesgo".equals(s.getRiskLevel())).count();
        long medium = students.stream().filter(s -> "Riesgo Medio".equals(s.getRiskLevel())).count();
        long low = students.stream().filter(s -> "Bajo Riesgo".equals(s.getRiskLevel())).count();

        return new DashboardSummary(total, avg, high, medium, low);
    }
}