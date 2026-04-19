package com.upc.edubridge.controller;

import com.upc.edubridge.model.TutoringSession;
import com.upc.edubridge.repository.TutoringRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/tutoring")
@CrossOrigin(origins = "*")
public class TutoringController {

    @Autowired
    private TutoringRepository tutoringRepository;

    @GetMapping
    public List<TutoringSession> getAllSessions() {
        return tutoringRepository.findAll();
    }
}