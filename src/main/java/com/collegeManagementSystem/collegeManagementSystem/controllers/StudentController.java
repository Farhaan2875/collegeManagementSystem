package com.collegeManagementSystem.collegeManagementSystem.controllers;


import com.collegeManagementSystem.collegeManagementSystem.dtos.StudentDTO;
import com.collegeManagementSystem.collegeManagementSystem.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/student")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping(path = "/{studentId}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable(name = "studentId") Long id){
        Optional<StudentDTO> studentDTO = studentService.findStudentById(id);
        return studentDTO.map(studentDTO1 -> ResponseEntity.ok(studentDTO1))
                .orElseThrow(() -> new RuntimeException("no student found"));



    }
}
