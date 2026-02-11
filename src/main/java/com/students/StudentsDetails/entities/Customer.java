package com.students.StudentsDetails.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
//MANY-TO-ONE
@Entity
public class Customer {

    @Id
    private int customerId;
    private String customerName;
}

