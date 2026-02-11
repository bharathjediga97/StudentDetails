package com.students.StudentsDetails.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.students.StudentsDetails.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
