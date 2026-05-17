package com.collegeManagementSystem.collegeManagementSystem.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "professors")
public class ProfessorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String title;

    @OneToMany(mappedBy = "professor")
    private Set<SubjectEntity> subjectEntityList = new HashSet<>();

    @ManyToMany(mappedBy = "professors")
    private Set<StudentEntity> studentEntitySet = new HashSet<>();

}
