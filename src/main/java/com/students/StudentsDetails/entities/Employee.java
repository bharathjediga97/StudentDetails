package com.students.StudentsDetails.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
//
@Entity
public class Employee {

    @Id
    private int employeeId;
    private String employeeName;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
