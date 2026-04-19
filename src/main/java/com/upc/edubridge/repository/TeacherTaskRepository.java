package com.upc.edubridge.repository;
import com.upc.edubridge.model.TeacherTask;
import org.springframework.data.jpa.repository.JpaRepository;
public interface TeacherTaskRepository extends JpaRepository<TeacherTask, Long> {}