package com.students.StudentsDetails.entities;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Course {

	@Id
    private int courseId;
    private String courseName;

    @ManyToMany(mappedBy = "courses")
    private List<Student> students;
}

