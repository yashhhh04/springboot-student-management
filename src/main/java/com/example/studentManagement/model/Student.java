package com.example.studentManagement.model;

import jakarta.persistence.*;          // For JPA annotations
import jakarta.validation.constraints.*;  // For validation annotations

@Entity                       // Marks this class as a JPA entity (table in DB)
@Table(name = "students")     // Table name in DB
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // Auto-increment ID
    private Long id;

    @NotBlank(message = "Name is required")   // Validation: cannot be empty
    private String name;

    @Email(message = "Provide a valid email") // Validation: must be an email
    private String email;

    private String course;   // Which course the student is enrolled in

    // Default constructor (required by JPA)
    public Student() {}

    // Constructor with fields (optional, good for testing)
    public Student(String name, String email, String course) {
        this.name = name;
        this.email = email;
        this.course = course;
    }

    // Getters and Setters (required for JPA)
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }
}
