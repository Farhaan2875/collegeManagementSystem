package com.collegeManagementSystem.collegeManagementSystem.repository;

import com.collegeManagementSystem.collegeManagementSystem.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentEntityRepository extends JpaRepository<StudentEntity, Long> {
}