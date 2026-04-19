package com.upc.edubridge.controller;

import com.upc.edubridge.model.TeacherTask;
import com.upc.edubridge.repository.TeacherTaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teacher-tasks")
@CrossOrigin(origins = "*")
public class TeacherTaskController {

    @Autowired
    private TeacherTaskRepository teacherTaskRepository;

    @GetMapping
    public List<TeacherTask> getAll() {
        return teacherTaskRepository.findAll();
    }
}