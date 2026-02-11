package com.students.StudentsDetails.entities;


import java.util.List;
import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    private int studentId;
    private String studentName;

    @ManyToMany
    @JoinTable(
        name = "student_course",
        joinColumns = @JoinColumn(name = "student_id"),
        inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Course> courses;
}


