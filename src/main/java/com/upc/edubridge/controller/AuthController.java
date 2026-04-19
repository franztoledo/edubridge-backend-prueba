package com.upc.edubridge.controller;

import com.upc.edubridge.model.Student;
import com.upc.edubridge.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        // 1. LOGIN PROFESOR
        if ("petermontalvo@upc.edu.pe".equals(email) && "PeterMontalvo".equals(password)) {
            return ResponseEntity.ok(Map.of(
                    "id", 0,
                    "name", "Peter Montalvo",
                    "role", "docente"
            ));
        }

        // 2. LOGIN ESTUDIANTE
        return studentRepository.findAll().stream()
                .filter(s -> email.equals(s.getEmail()) && password.equals(s.getPassword()))
                .findFirst()
                .map(s -> ResponseEntity.ok(Map.of(
                        "id", s.getId(),
                        "name", s.getName(),
                        "role", "estudiante"
                )))
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Correo o contraseña incorrectos")));
    }
}