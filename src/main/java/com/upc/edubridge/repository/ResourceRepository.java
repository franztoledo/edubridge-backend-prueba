package com.upc.edubridge.repository;
import com.upc.edubridge.model.Resource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResourceRepository extends JpaRepository<Resource, Long> {}