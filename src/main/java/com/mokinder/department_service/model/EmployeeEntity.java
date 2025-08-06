package com.mokinder.department_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne; // For the relationship back to Department
import jakarta.persistence.JoinColumn; // For the foreign key column
import jakarta.persistence.Table;

@Entity
@Table(name = "employees") // Maps to your 'employees' table in the database
public class EmployeeEntity { // <-- This is a regular class

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ManyToOne relationship to Department
    @ManyToOne
    @JoinColumn(name = "departmentId", nullable = false) // 'department_id' is the foreign key column in 'employees' table
    private Department department; // <-- Link to the Department entity

    private String name;
    private int age;
    private String position;

    // JPA requires a no-argument constructor
    protected EmployeeEntity() {
    }

    // Add other constructors as needed (e.g., without ID for new entities, with ID for existing)
    public EmployeeEntity(Department department, String name, int age, String position) {
        this.department = department;
        this.name = name;
        this.age = age;
        this.position = position;
    }

    // ... Getters and Setters for all fields ...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    // ... toString(), equals(), hashCode() ...
}
