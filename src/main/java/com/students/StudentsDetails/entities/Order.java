package com.students.StudentsDetails.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "orders")
public class Order {

    @Id
    private int orderId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
