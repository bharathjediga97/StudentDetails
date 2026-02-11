package com.students.StudentsDetails.entities;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class Profile {

    @Id
    private int profileId;
    private String email;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;
}


    /* ===================== 2️⃣ MANY TO ONE ===================== */
    // Many laptops belong to one student
    // @ManyToOne
    // @JoinColumn(name = "student_id")
    // private Student student;

    /* ===================== 3️⃣ ONE TO MANY ===================== */
    // One laptop used by many students (example only)
    // @OneToMany(mappedBy = "laptop")
    // private List<Student> students;

    /* ===================== 4️⃣ MANY TO MANY ===================== */
    // @ManyToMany(mappedBy = "laptops")
    // private List<Student> students;

    