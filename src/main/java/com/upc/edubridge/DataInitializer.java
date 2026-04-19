package com.upc.edubridge;

import com.upc.edubridge.model.*;
import com.upc.edubridge.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final TutoringRepository tutoringRepository;
    private final ResourceRepository resourceRepository;
    private final TeacherTaskRepository teacherTaskRepository;

    public DataInitializer(StudentRepository studentRepository,
                           TutoringRepository tutoringRepository,
                           ResourceRepository resourceRepository,
                           TeacherTaskRepository teacherTaskRepository) {
        this.studentRepository = studentRepository;
        this.tutoringRepository = tutoringRepository;
        this.resourceRepository = resourceRepository;
        this.teacherTaskRepository = teacherTaskRepository;
    }

    @Override
    public void run(String... args) throws Exception {

        // 1. CARGA DE ESTUDIANTES
        if (studentRepository.count() == 0) {
            studentRepository.saveAll(Arrays.asList(
                    new Student(null, "Pepito Flores", "pepito@upc.edu.pe", "12345", 58.0, 8, "Alto Riesgo", "11vo"),
                    new Student(null, "Ana Sofía Torres", "ana@upc.edu.pe", "12345", 62.0, 6, "Riesgo Medio", "10mo"),
                    new Student(null, "Diego Ramírez", "diego@upc.edu.pe", "12345", 59.0, 9, "Alto Riesgo", "12vo"),
                    new Student(null, "Laura Vega", "laura@upc.edu.pe", "12345", 65.0, 5, "Riesgo Medio", "11vo"),
                    new Student(null, "Carlos Mendoza", "u20231c416@upc.edu.pe", "12345", 92.0, 98, "Bajo Riesgo", "12vo")
            ));
            System.out.println(">> EduBridge: Estudiantes cargados.");
        }

        // 2. CARGA DE TUTORÍAS
        if (tutoringRepository.count() == 0) {
            tutoringRepository.saveAll(Arrays.asList(
                    new TutoringSession(null, "Cálculo Diferencial", "Prof. García", LocalDateTime.now().plusHours(2), 8, "Confirmada"),
                    new TutoringSession(null, "Mecánica Cuántica", "Prof. Martínez", LocalDateTime.now().plusHours(4), 6, "Confirmada"),
                    new TutoringSession(null, "Química Orgánica", "Prof. López", LocalDateTime.now().plusDays(1), 5, "Pendiente")
            ));
            System.out.println(">> EduBridge: Tutorías cargadas.");
        }

        // 3. CARGA DE RECURSOS
        if (resourceRepository.count() == 0) {
            resourceRepository.saveAll(Arrays.asList(
                    new Resource(null, "PDF", "Guía Completa de Cálculo Diferencial", "Matemáticas", "Pensamiento matemático avanzado", "145 descargas • 2.4 MB", 4.8, "https://images.unsplash.com/photo-1635070041078-e363dbe005cb?w=400"),
                    new Resource(null, "Video", "Introducción a la Mecánica Cuántica", "Física", "Análisis científico", "201 vistas • 45 min", 4.9, "https://images.unsplash.com/photo-1636466497217-26a8cbeaf0aa?w=400"),
                    new Resource(null, "PDF", "Química Orgánica - Compuestos", "Química", "Análisis molecular", "108 descargas • 3.1 MB", 4.7, "https://images.unsplash.com/photo-1532187863486-abf9d39d6618?w=400"),
                    new Resource(null, "Video", "Programación en Python - Nivel Intermedio", "Informática", "Desarrollo de software", "423 vistas • 1h 20min", 4.9, "https://images.unsplash.com/photo-1587620962725-abab7fe55159?w=400")
            ));
            System.out.println(">> EduBridge: Recursos cargados.");
        }

        // 4. CARGA DE TAREAS DOCENTES
        if (teacherTaskRepository.count() == 0) {
            teacherTaskRepository.saveAll(Arrays.asList(
                    new TeacherTask(null, "Informe Trimestral", "Alta", "Pendiente", 45, "10 Abr 2026"),
                    new TeacherTask(null, "Evaluación de Competencias", "Media", "Pendiente", 60, "12 Abr 2026"),
                    new TeacherTask(null, "Reporte de Progreso", "Baja", "En proceso", 80, "15 Abr 2026")
            ));
            System.out.println(">> EduBridge: Tareas docentes cargadas.");
        }
    }
}