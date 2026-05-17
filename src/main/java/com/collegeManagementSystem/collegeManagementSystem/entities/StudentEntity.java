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
@Table(name = "students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String name;

    @OneToOne(mappedBy = "student")
    private AdmissionRecordEntity admissionRecordEntity;

    @ManyToMany//student is the owning side
    @JoinTable(name = "student_professors")
    private Set<ProfessorEntity> professors = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "student_subjects") //studen is the owning side
    private Set<SubjectEntity> subjects = new HashSet<>();

}
