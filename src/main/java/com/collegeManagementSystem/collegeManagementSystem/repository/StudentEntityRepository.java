package com.collegeManagementSystem.collegeManagementSystem.repository;

import com.collegeManagementSystem.collegeManagementSystem.entities.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentEntityRepository extends JpaRepository<StudentEntity, Long> {
}