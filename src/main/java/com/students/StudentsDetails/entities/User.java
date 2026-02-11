package com.students.StudentsDetails.entities;

import java.util.List;


import jakarta.persistence.*;

@Entity
public class User {

    @Id
    private int userId;
    private String name;

    @OneToOne(mappedBy = "user", cascade = CascadeType.ALL)
    private Profile profile;
}


    /* ===================== 2️⃣ ONE TO MANY ===================== */
    // One student has many laptops
    // @OneToMany(mappedBy = "student")
    // private List<Laptop> laptops;

    /* ===================== 3️⃣ MANY TO ONE ===================== */
    // Many students belong to one laptop (rare case, example only)
    // @ManyToOne
    // @JoinColumn(name = "laptop_id")
    // private Laptop laptop;

    /* ===================== 4️⃣ MANY TO MANY ===================== */
    // Many students use many laptops
    // @ManyToMany
    // @JoinTable(
    //     name = "student_laptop",
    //     joinColumns = @JoinColumn(name = "student_id"),
    //     inverseJoinColumns = @JoinColumn(name = "laptop_id")
    // )
    // private List<Laptop> laptops;

    