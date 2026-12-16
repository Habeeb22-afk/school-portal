package org.example.schoolportal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String className;

    public Student() {}

    public Student(String name, String className) {
        this.name = name;
        this.className = className;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getClassName() { return className; }
    public void setName(String name) { this.name = name; }
    public void setClassName(String className) { this.className = className; }
}