package com.example.studentms.entity;

import jakarta.persistence.*;

@Entity
@Table (name="departments")

public class Department {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String departmentCode;
    private String departmentName;
    private String description;

    public Department(){
    }
    public Department(String departmentCode, String departmentName, String description) {
        this.departmentCode = departmentCode;
        this.departmentName = departmentName;
        this.description = description;
    }
    public Long getId() {
        return id;
    }
    public String getDepartmentCode() {
        return departmentCode;
    }
    public String getDepartmentName() {
        return departmentName;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

}
