package com.collegeManagementSystem.collegeManagementSystem.services;


import com.collegeManagementSystem.collegeManagementSystem.dtos.StudentDTO;
import com.collegeManagementSystem.collegeManagementSystem.entities.StudentEntity;
import com.collegeManagementSystem.collegeManagementSystem.repository.StudentEntityRepository;
import org.springframework.stereotype.Service;
import org.modelmapper.ModelMapper;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentEntityRepository studentEntityRepository;
    private final ModelMapper modelMappper;

    public StudentService(StudentEntityRepository studentEntityRepository, ModelMapper modelMapper) {
        this.studentEntityRepository = studentEntityRepository;
        this.modelMappper = modelMapper;
    }

    public Optional<StudentDTO> findStudentById(Long id) {
        return studentEntityRepository.findById(id).map(studentEntity -> modelMappper.map(studentEntity, StudentDTO.class));

    }
}
